package fr.epita.proxibanque_david_mvoula.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.HashSet;
import java.util.Set;


@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class AgencyDirector extends Person {

    @GeneratedValue
    @Id
    Long id;


    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "id")
    private Agency agency;

    @OneToMany(mappedBy = "director", cascade = CascadeType.ALL, orphanRemoval = true)
    Set<BankAdvisor> bankAdvisors = new HashSet<>();


}
