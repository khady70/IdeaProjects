package sn.edu.isepat.tic.dfe.p6.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "Filiere")

public class Filiere {
    @Id
    @Column(length = 10)
    private String code;
    private String nom;
    private String description;

    @ManyToOne
    private Departement departement;

}

