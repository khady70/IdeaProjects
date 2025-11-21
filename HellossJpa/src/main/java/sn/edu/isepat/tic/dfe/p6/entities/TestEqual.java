// test equal 
package sn.edu.isepat.tic.dfe.p6;

import sn.edu.isepat.tic.dfe.p6.entities.Apprenant;

public class TestEqual {
    public static void main(String[] args) {
        Apprenant a1=new Apprenant();
        a1.setId(1);
        a1.setPrenom("Fatou");
        a1.setNom("Ndiaye");
        a1.setAdresse("Bignona");
        System.out.println(a1);
        System.out.println("a1="+a1);

        Apprenant a2 =new Apprenant();
        a2.setId(1);
        a2.setPrenom("Fatou");
        a2.setNom("Ndiaye");
        a2.setAdresse("Bignona");
        System.out.println(a2);
        System.out.println("a2="+ a2);
        Apprenant a3=a1;

        if(a1==a2){
            System.out.println("a1==a2");
        }else{
            System.out.println("a1!a2");
        }
        if(a1==a3){
            System.out.println("a1==a3");
        }else{
            System.out.println("a1!a3");
        }

        if(a1.equals(a2)){
            System.out.println("a1 equal a2");
        }else{
            System.out.println("a1 not equal a2");
        }

    }
}