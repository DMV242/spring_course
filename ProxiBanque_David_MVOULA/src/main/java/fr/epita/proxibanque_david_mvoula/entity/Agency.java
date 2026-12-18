package fr.epita.proxibanque_david_mvoula.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class Agency {


    @GeneratedValue
    @Id
    Long id;

    String nom;
    LocalDateTime created_at;
}
