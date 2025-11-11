import java.util.Scanner;
class Sumofhalf{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the array elemnets");
        for(int i=0;i<n;i++){   
            arr [i]=sc.nextInt();
        }
        int sum1=0;
        int sum2=0;
        for(int i=0;i<n/2;i++){
            sum1+=arr[i];
        } 
        for(int i=n/2;i<n;i++){
            sum2+=arr[i];
        }
        System.out.println("the sum of first half and second half are:"+sum1+" "+sum2);

    }
}