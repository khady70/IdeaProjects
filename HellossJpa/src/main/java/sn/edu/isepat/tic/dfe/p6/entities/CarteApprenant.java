package sn.edu.isepat.tic.dfe.p6.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class CarteApprenant {
    @Id
    @Column(length =20 )
    private   String numero;

    @Column(nullable = false)
    private LocalDate dateCreation;

    @Column(nullable = false)
    private LocalDate dateExpiration;

    @OneToOne  // relation de type un a un

    @JoinColumn(nullable = false)//une carte Apprenant obligatoirement a un Apprenant
    private  Apprenant apprenant;

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public Apprenant getApprenant() {
        return apprenant;
    }

    public void setApprenant(Apprenant apprenant) {
        this.apprenant = apprenant;
    }
}
