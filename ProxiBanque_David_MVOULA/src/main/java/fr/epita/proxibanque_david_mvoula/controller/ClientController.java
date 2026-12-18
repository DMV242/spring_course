package fr.epita.proxibanque_david_mvoula.controller;

import fr.epita.proxibanque_david_mvoula.dto.ClientDto;
import fr.epita.proxibanque_david_mvoula.dto.CreateClientDto;
import fr.epita.proxibanque_david_mvoula.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("clients")
public class ClientController {

    private final ClientService clientService;

    @GetMapping
    List<ClientDto> clients() {
        return clientService.allClients();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ClientDto createClient(@Valid @RequestBody CreateClientDto dto) {
        return clientService.createClient(dto);
    }

    @PutMapping("{id}")
    ClientDto updateClient(@PathVariable Long id, @Valid @RequestBody CreateClientDto dto) {
        return clientService.updateClient(id, dto);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
    }
}
