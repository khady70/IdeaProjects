package sn.edu.isepat.tic.dfe.p6;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sn.edu.isepat.tic.dfe.p6.entities.*;

import java.time.LocalDate;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("dfePU");
        EntityManager em=emf.createEntityManager();

        Apprenant a1=new Apprenant();
        a1.setPrenom("Fatou");
        a1.setNom("Ndiaye");
        a1.setId(1);
        a1.setAdresse("Mariste");

        Apprenant a2=new Apprenant();
        a2.setPrenom("Coumba");
        a2.setNom("Ndiaye");
        a2.setId(2);
        a2.setAdresse("Mariste");

        CarteApprenant carteCoumba=new CarteApprenant();
        carteCoumba.setApprenant(a2);
        carteCoumba.setNumero("ISEPAT2025P6309");
        carteCoumba.setDateCreation(LocalDate.now());
        carteCoumba.setDateExpiration(LocalDate.of(2027,12,31));

        Departement info=new Departement();
        info.setCode("Tic");
        info.setNom("informatique");

        Departement mecanique=new Departement();
        info.setCode("meca");
        info.setNom("automobile");

        Filiere dfe=new Filiere();
        dfe.setCode("dfe");
        dfe.setNom("dev front");
        dfe.setDepartement(info);

        Filiere apd=new Filiere();
        apd.setCode("apd");
        apd.setNom("administration pd");
        apd.setDepartement(info);

        Filiere elect=new Filiere();
        elect.setCode("elect");
        elect.setNom("electricite");
        elect.setDepartement(mecanique);




        SalleDeClasse s313=new SalleDeClasse();
        s313.setNumero(313);
        s313.setEtage(2);
        s313.setEquipInformatique(true);
        s313.setFilieres(List.of(dfe,apd));





        //Dubut transaction
        em.getTransaction().begin();
        em.persist(info);
        em.persist(mecanique);

        em.persist(dfe);
        em.persist(apd);
        em.persist(elect);

        em.persist(s313);

        em.persist(a1);
        em.persist(a2);
        em.persist(carteCoumba);
        em.getTransaction().commit();
        em.close();
        emf.close();

    }
}