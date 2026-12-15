
import java.util.Scanner;

public  class EXERCICES {

    public static void main(String[] args) {
    String conversion;
    String reponse="o"
     ;

    Scanner sc =new Scanner(System.in);
    
   
    System.out.println("veux convertir en celsius ou fahrenheit :");
    conversion=sc.nextLine();
    while (reponse.equals("o")) {
        if(conversion.equals("celsius")){
            System.out.println("entrez le degre en fahrenheit:");
            double nombre1=sc.nextInt();
            double celsius= ((nombre1-32)*5)/9;
            
            System.out.println("la valeur en celsius est  "+celsius);


        }
        else if (conversion.equals("fahrenheit")){
            System.out.println("entrez le degre en celsius");
            double nombre2=sc.nextInt();
            double fahrenheit=(9/5*(nombre2+32));
            System.out.println("la valeur en fahrenheit est "+fahrenheit);
        

        }
        else {
            System.out.println("conversion inconnue");
        }
       

        
    }
     System.out.println("voulez vous continuez o/n");
        reponse=sc.nextLine();
    System.out.println("bye");
     
    
    
    

    
    
    

    }
}
    
        
       
    
    
    
    



