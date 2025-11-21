package sn.edu.isepat.tic.dfe.p6.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

import java.util.List;

@Entity
public class SalleDeClasse {
    @Id
   private   int numero;
   private int etage;
   private boolean equipInformatique;

  @ManyToMany
   private List<Filiere> filieres;

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getEtage() {
        return etage;
    }

    public void setEtage(int etage) {
        this.etage = etage;
    }

    public boolean isEquipInformatique() {
        return equipInformatique;
    }

    public void setEquipInformatique(boolean equipInformatique) {
        this.equipInformatique = equipInformatique;
    }

    public List<Filiere> getFilieres() {
        return filieres;
    }

    public void setFilieres(List<Filiere> filieres) {
        this.filieres = filieres;
    }
}
