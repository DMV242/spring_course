package fr.epita.proxibanque_david_mvoula.repository;

import fr.epita.proxibanque_david_mvoula.entity.BankAdvisor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAdvisorRepository extends JpaRepository<BankAdvisor, Long> {
}
