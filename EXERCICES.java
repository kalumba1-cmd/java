
import java.util.Scanner;

public  class EXERCICES {

    public static void main(String[] args) {
    String prenom;
    char reponse='o';

    Scanner sc =new Scanner(System.in);
    while (reponse=='o') {
        System.out.println("entrez votre prenom:");
        prenom=sc.nextLine();
        System.out.println("bonjour "+prenom);
        System.out.println("vous levez continuez o/n");
        reponse=sc.nextLine().charAt(0);

        
    }
    System.out.println("bye");
    

    
    
    

    }
}
    
        
       
    
    
    
    



