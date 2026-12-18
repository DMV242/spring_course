package fr.epita.proxibanque_david_mvoula.entity;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
abstract class Person {

    String nom;
    String prenom;
}
