package sn.edu.isepat.tic.dfe.p6.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

import java.util.Objects;

@Entity
public class Apprenant {
    @Id
    private int id ;
    private String prenom;
    private String nom;
    private String adresse;



    @OneToOne(mappedBy = "Apprenant")
    private CarteApprenant carte;


    @ManyToOne
    private Filiere filiere;

    @ManyToOne
    private Promo promo;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    @Override
    public String toString() {
        return "Apprenant{" +
                "id=" + id +
                ", prenom='" + prenom + '\'' +
                ", nom='" + nom + '\'' +
                ", adresse='" + adresse + '\'' +
                '}';

    }
//    @Override
//    public String toString() {
//        return "Apprenant "+prenom+" "+nom;
//    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Apprenant apprenant = (Apprenant) o;
        return id == apprenant.id && Objects.equals(prenom, apprenant.prenom) && Objects.equals(nom, apprenant.nom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, prenom, nom);
    }
}