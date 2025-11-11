import java.util.Scanner;

public class Matrixmultiplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter rows and columns of first matrix: ");
        int m=sc.nextInt();
        int n=sc.nextInt();

        System.out.println("Enter rows and columns of second matrix: ");
        int a=sc.nextInt();
        int b=sc.nextInt();

        if(n==a){
            int arr1[][]=new int[m][n];
            System.out.println("Enter elements of first matrix: ");
            for(int i=0;i<m;i++){
                System.out.println("Enter "+(i+1)+" row elements: ");
                for(int j=0;j<n;j++){
                    arr1[i][j]=sc.nextInt();
                }
            }
            int arr2[][]=new int[a][b];
            System.out.println("Enter elements of second matrix: ");
            for(int i=0;i<m;i++){
                System.out.println("Enter "+(i+1)+" row elements: ");
                for(int j=0;j<n;j++){
                    arr2[i][j]=sc.nextInt();
                }
            }

            int res[][]=new int[m][b];
            
            // Matrix multiplication 
            for (int i = 0; i < m; i++) {
            for (int j = 0; j < b; j++) {
                for (int k = 0; k < a; k++)
                    res[i][j] += arr1[i][k] * arr2[k][j];
            }
        }

        //Printing the resultant matrix
        System.out.println("Resultant matrix is: ");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(res[i][j]+"  ");
            }
            System.out.println();
        }


        }
    else{
        System.out.println("Matrix multiplication not possible...");
    }

    }
}
