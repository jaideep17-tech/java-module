import java.util.Arrays;
import java.util.Scanner;
public class Nthlargestsmallest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int len=sc.nextInt();
        int[] arr=new int[len];
        System.out.println("Enter the array element");
        for(int i=0;i<len;i++){
        arr[i]=sc.nextInt();
    }
    Arrays.sort(arr);
    System.out.println("Enter the number to find the nth largest and smallest");
    int n=sc.nextInt();
    System.out.println("The nth largest element is"+arr[len-n]);
    System.out.println("The nth smallest element is"+arr[n-1]);
    }

}
