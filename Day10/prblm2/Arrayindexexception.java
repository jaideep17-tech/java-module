package prblm2;
import java.util.Scanner;
public class Arrayindexexception {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in); 
      System.out.println(" ");
      int n=sc.nextInt();
      int arr[]=new int[n];
       System.out.println("Enter the elements of array");
      try {
        //System.out.println("Enter the elements of array");
        for (int i=0;i<=n;i++){
            arr[i]=sc.nextInt();
        }
      }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of bounds.");
        } finally {
            System.out.println("Operation complete.");
            sc.close(); // Good practice to close the scanner
        }
    
    }
  
    
}
