package fr.epita.proxibanque_david_mvoula.controller;

import fr.epita.proxibanque_david_mvoula.entity.Agency;
import fr.epita.proxibanque_david_mvoula.entity.AgencyDirector;
import fr.epita.proxibanque_david_mvoula.entity.BankAdvisor;
import fr.epita.proxibanque_david_mvoula.entity.Client;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ClientControllerTests {

    @Autowired
    MockMvc mvc;

    @Autowired
    EntityManager em;

    @Test
    void listsClients() throws Exception {
        BankAdvisor advisor = persistAdvisor();
        Client client = new Client();
        client.setNom("MVOULA");
        client.setPrenom("David");
        client.setBankAdvisor(advisor);
        em.persist(client);

        mvc.perform(get("/clients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(client.getId()))
                .andExpect(jsonPath("$[0].nom").value("MVOULA"))
                .andExpect(jsonPath("$[0].prenom").value("David"));
    }

    @Test
    void createsClient() throws Exception {
        BankAdvisor advisor = persistAdvisor();

        createClient("MVOULA", advisor.getId())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.nom").value("MVOULA"))
                .andExpect(jsonPath("$.prenom").value("David"));

        Client saved = em.createQuery("from Client", Client.class).getSingleResult();
        assertEquals(advisor.getId(), saved.getBankAdvisor().getId());
    }

    @Test
    void rejectsInvalidClient() throws Exception {
        createClient("", 1L).andExpect(status().isUnprocessableContent());
        createClient("David", null).andExpect(status().isUnprocessableContent());
        createClient("David", -1L)
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Le conseiller avec cet id n'existe pas."));
    }

    private ResultActions createClient(String nom, Long advisorId) throws Exception {
        return mvc.perform(post("/clients")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"nom": "%s", "prenom": "David", "bankAdvisorId": %s}
                        """.formatted(nom, advisorId)));
    }

    private BankAdvisor persistAdvisor() {
        Agency agency = new Agency();
        em.persist(agency);
        AgencyDirector director = new AgencyDirector();
        director.setAgency(agency);
        em.persist(director);
        BankAdvisor advisor = new BankAdvisor();
        advisor.setDirector(director);
        em.persist(advisor);
        return advisor;
    }
}
