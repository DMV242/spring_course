package fr.epita.proxibanque_david_mvoula.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateClientDto(@NotBlank String nom, @NotBlank String prenom, @NotNull Long bankAdvisorId) {
}
