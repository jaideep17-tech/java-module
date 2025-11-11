package prblm3;

public class Nullpointerexception {
    public static void main(String[] args) {
     
        try{
            String size=null;
            System.out.println(size.length());
        }catch(NullPointerException e){
            System.out.println("NullPointerException"); 
        }finally{
            System.out.println("operation completed ");
        }
      
        
    }
}