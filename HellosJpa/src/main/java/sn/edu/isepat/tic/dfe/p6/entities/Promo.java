package sn.edu.isepat.tic.dfe.p6.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "promo")
public class Promo {
    public class Prmo{
        @Id
        private int numero;
        private LocalDate debut;
        private LocalDate fin;
        private String description;

    }
}
