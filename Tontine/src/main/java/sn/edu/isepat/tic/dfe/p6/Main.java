package sn.edu.isepat.tic.dfe.p6;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sn.edu.isepat.tic.dfe.p6.entities.Membre;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public   static void main() {
      EntityManagerFactory emf= Persistence.createEntityManagerFactory("dfePU");
      EntityManager em = emf.createEntityManager();

      Membre m1=new Membre();
      m1.setNom("Diop");
      m1.setPrenom("Fatou");
      m1.setId(1);
      m1.setAdresse("Dakar");
      m1.setTel("77 xxx xx xx");


      Membre m2=new Membre();
      m2.setPrenom("Awa");
      m2.setNom("Fall");
      m2.setId(2);
      m2.setAdresse("Thiadiaye");

      // Debut Transaction
      em.getTransaction().begin();
      em.persist(m1);
      em.persist(m2);
      em.getTransaction().commit();
      em.close();
      emf.close();
    }
}
