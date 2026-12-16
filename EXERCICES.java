
import java.util.Scanner;

public  class EXERCICES {

    public static void main(String[] args) {
;
    String reponse="o"
     ;

    Scanner sc =new Scanner(System.in);
    do {
        System.err.println("1.convertir celsius vers fahrenheit");
        System.err.println("2.convertir fareheinheit vers celscius");
        int choix = sc.nextInt();

        if(choix==1){
            System.out.println("entrez la valeur en celsius :");
            double celsius =sc.nextFloat();
            double fahrenheit=((celsius*9.0/5)+32);
            System.out.println("la valeur en celsius est : "+fahrenheit+"F");
            
        }
        else if(choix==2){
            System.out.println("entrez la valeur en fahrenheit :");
            double fahrenheit=sc.nextFloat();
            double celsius=(fahrenheit-32)*5.0/9;
            System.out.println("la valeur en fahrenheit est :"+celsius+"C");
        }
        else{
            System.out.println("valeur invalide");
        }
        System.out.println("voulez-vous continuer o/n:");
        reponse=sc.next();
        
    } while (reponse.equalsIgnoreCase("o"));

    System.out.println("Fin du programme.");
    sc.close();
    }
}
    
        
       
    
    
    
    



