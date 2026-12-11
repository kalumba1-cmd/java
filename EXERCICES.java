public  class EXERCICES {

    public static void main(String[] args) {
    
    
        EXERCICES.decompter(5); 
       
    }
    public static  int decompter(final int valeur){
        if(valeur<0){
            return 0;
              
            
        }
        System.out.println(valeur);
        return decompter(valeur-1);
    }
    
}


