package sn.edu.isepat.tic.dfe.p6;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sn.edu.isepat.tic.dfe.p6.entities.Apprenant;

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

        //Dubut transaction
        em.getTransaction().begin();
        em.persist(a1);
        em.persist(a2);
        em.getTransaction().commit();
        em.close();
        emf.close();

    }
}
