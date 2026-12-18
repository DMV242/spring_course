package fr.epita.proxibanque_david_mvoula.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class BankAdvisor extends Person {

    @Id
    @GeneratedValue
    private Long id;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "director_id", nullable = false)
    AgencyDirector director;
}
