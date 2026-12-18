package fr.epita.proxibanque_david_mvoula.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class Client extends Person {


    @GeneratedValue
    @Id
    Long id;
    String nom;
    String prenom;




    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bankAdvisor_id", nullable = false)
    BankAdvisor bankAdvisor;
}
