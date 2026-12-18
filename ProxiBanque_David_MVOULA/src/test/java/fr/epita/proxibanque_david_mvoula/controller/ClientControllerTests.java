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
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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
        Agency agency = new Agency();
        em.persist(agency);
        AgencyDirector director = new AgencyDirector();
        director.setAgency(agency);
        em.persist(director);
        BankAdvisor advisor = new BankAdvisor();
        advisor.setDirector(director);
        em.persist(advisor);
        Client client = new Client();
        client.setNom("David");
        client.setPrenom("MVOULA");
        client.setBankAdvisor(advisor);
        em.persist(client);

        mvc.perform(get("/clients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(client.getId()))
                .andExpect(jsonPath("$[0].nom").value("David"))
                .andExpect(jsonPath("$[0].prenom").value("MVOULA"));
    }
}
