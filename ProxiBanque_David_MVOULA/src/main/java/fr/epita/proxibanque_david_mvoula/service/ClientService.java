package fr.epita.proxibanque_david_mvoula.service;

import fr.epita.proxibanque_david_mvoula.dto.ClientDto;
import fr.epita.proxibanque_david_mvoula.dto.CreateClientDto;

import java.util.List;

public interface ClientService {
    List<ClientDto> allClients();

    ClientDto createClient(CreateClientDto dto);

    ClientDto updateClient(Long id, CreateClientDto dto);

    void deleteClient(Long id);
}
