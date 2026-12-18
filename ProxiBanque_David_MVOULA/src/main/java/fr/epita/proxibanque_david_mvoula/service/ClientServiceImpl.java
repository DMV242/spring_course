package fr.epita.proxibanque_david_mvoula.service;

import fr.epita.proxibanque_david_mvoula.dto.ClientDto;
import fr.epita.proxibanque_david_mvoula.dto.CreateClientDto;
import fr.epita.proxibanque_david_mvoula.entity.BankAdvisor;
import fr.epita.proxibanque_david_mvoula.entity.Client;
import fr.epita.proxibanque_david_mvoula.mapper.ClientMapper;
import fr.epita.proxibanque_david_mvoula.repository.BankAdvisorRepository;
import fr.epita.proxibanque_david_mvoula.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repository;
    private final BankAdvisorRepository bankAdvisorRepository;
    private final ClientMapper mapper;

    public List<ClientDto> allClients() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    public ClientDto createClient(CreateClientDto dto) {
        return mapper.toDto(repository.save(mapper.toEntity(dto, findBankAdvisor(dto.bankAdvisorId()))));
    }

    public ClientDto updateClient(Long id, CreateClientDto dto) {
        Client client = findClient(id);
        client.setNom(dto.nom());
        client.setPrenom(dto.prenom());
        client.setBankAdvisor(findBankAdvisor(dto.bankAdvisorId()));
        return mapper.toDto(repository.save(client));
    }

    public void deleteClient(Long id) {
        repository.delete(findClient(id));
    }

    private Client findClient(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Le client avec cet id n'existe pas."));
    }

    private BankAdvisor findBankAdvisor(Long id) {
        return bankAdvisorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Le conseiller avec cet id n'existe pas."));
    }
}
