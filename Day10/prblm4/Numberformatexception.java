package prblm4;
import java.util.Scanner;
public class Numberformatexception {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            int n = Integer.parseInt(sc.nextLine());
            System.out.println("You entered: "+n);
        }catch(NumberFormatException e){
            System.out.println("Invalid input. Please enter a valid integer.");
    }finally{
        System.out.println("Execution completed.");
    }
  }  
}
