package fr.epita.proxibanque_david_mvoula.mapper;

import fr.epita.proxibanque_david_mvoula.dto.ClientDto;
import fr.epita.proxibanque_david_mvoula.dto.CreateClientDto;
import fr.epita.proxibanque_david_mvoula.entity.BankAdvisor;
import fr.epita.proxibanque_david_mvoula.entity.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ClientMapper {

    ClientDto toDto(Client client);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "nom", source = "dto.nom")
    @Mapping(target = "prenom", source = "dto.prenom")
    @Mapping(target = "bankAdvisor", source = "bankAdvisor")
    Client toEntity(CreateClientDto dto, BankAdvisor bankAdvisor);
}
