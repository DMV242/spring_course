package fr.epita.proxibanque_david_mvoula.controller;

import fr.epita.proxibanque_david_mvoula.dto.ClientDto;
import fr.epita.proxibanque_david_mvoula.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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
}
