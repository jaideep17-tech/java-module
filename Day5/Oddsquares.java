
import java.util.Scanner;
class Oddsquares{
	public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size of array");
    int n=sc.nextInt();
    int[] arr=new int[n];
    System.out.println("Enter the array elemnets");
    for(int i=0;i<n;i++){
    	arr [i]=sc.nextInt();
    }
    int res=0;
    for(int i=1;i<n;i+=2){
    	res+=(arr[i]*arr[i]);
    }
    System.out.println("Sum of squares of odd indexes"+res);
	}
}