package fr.epita.proxibanque_david_mvoula.service;

import fr.epita.proxibanque_david_mvoula.dto.ClientDto;
import fr.epita.proxibanque_david_mvoula.mapper.ClientMapper;
import fr.epita.proxibanque_david_mvoula.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repository;
    private final ClientMapper mapper;

    public List<ClientDto> allClients() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }
}
