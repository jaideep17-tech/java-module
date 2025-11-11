import java.util.Scanner;

public class Arraydiagonalsum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter rows and columns of matrix: ");
        int m=sc.nextInt();
        int n=sc.nextInt();
        if(m==n){
            int arr[][]=new int[m][n];
                System.out.println("Enter elements of the matrix: ");
                for(int i=0;i<m;i++){
                    System.out.println("Enter "+(i+1)+" row elements: ");
                    for(int j=0;j<n;j++){
                        arr[i][j]=sc.nextInt();
                }
            }
            int sum=0;
            for(int i=0;i<m;i++){
                    for(int j=0;j<n;j++){
                        if(i==j){
                            sum+=arr[i][i];
                        }
                    }
            }
            System.out.println("Diagonal sum of the matrix is "+sum);

        }
        else{
            System.out.println("Diagonal sum not possible..");
        }
    }
}
