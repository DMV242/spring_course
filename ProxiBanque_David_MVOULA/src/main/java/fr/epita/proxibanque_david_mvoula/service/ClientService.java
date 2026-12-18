package fr.epita.proxibanque_david_mvoula.service;

import fr.epita.proxibanque_david_mvoula.dto.ClientDto;

import java.util.List;

public interface ClientService {
    List<ClientDto> allClients();
}
