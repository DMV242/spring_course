package fr.epita.proxibanque_david_mvoula.repository;
import fr.epita.proxibanque_david_mvoula.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long > {

}
