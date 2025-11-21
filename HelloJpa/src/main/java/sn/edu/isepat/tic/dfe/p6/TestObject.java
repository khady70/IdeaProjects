package sn.edu.isepat.tic.dfe.p6;

import sn.edu.isepat.tic.dfe.p6.entities.Apprenant;

public class TestObject {
    public static void main(String[] args){
        Apprenant a1=new Apprenant();
        a1.setId(1);
        a1.setNom("Ndiogou");
        a1.setPrenom("Soumare");
        a1.setAdresse("Thies");
        System.out.println(a1);
        System.out.println("a1="+a1);
    }
}
