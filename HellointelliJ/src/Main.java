import java.util.Scanner;

public class  Main{
    public static void main(String[] args){
        System.out.println("Bonjour from intelliJ");
        Scanner sc = new Scanner(System.in);
        int i=10;
        while (i>0){
            i++;
         Personne p=new Personne();
         System.out.println("Entrer votre prenom");
         String prenom=sc.nextLine();
         System.out.println("Entrer votre nom");
         String nom=sc.nextLine();

         p.prenom=prenom;
         p.nom=nom;

         System.out.println("je m'appelle "+ p.prenom+" "+ p.nom);
        }


    }

}



