import java.util.Scanner;
public class Matrixaddition {
    public static void main(String[] args) {
        
    
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter rows and columns of first matrix");
    int m=sc.nextInt();
    int n=sc.nextInt();
      
    System.out.println("Enter rows and columns of second matrix ");
    int a=sc.nextInt();
    int b=sc.nextInt();

    if(m==a && n==b){
        int arr1[][]=new int[m][n];
        System.out.println("Enter elements of first array");
        for(int i=0;i<m;i++){
            System.out.println("Enter"+(i+1)+"row element");
        
        for(int j=0;j<n;j++){
            arr1[i][j]=sc.nextInt();
        }
    }

    int arr2[][]=new int[m][n];
    System.out.println("Enter the elements of second array");
    for(int i=0;i<m;i++){
    System.out.println("Enter"+(i+1)+"row element");
      for(int j=0;j<n;j++){
        arr2[i][j]=sc.nextInt();
      }
} 
int res[][]=new int[m][n];
  for(int i=0;i<m;i++){
    for(int j=0;j<n;j++){
        res[i][j]=arr1[i][j]+arr2[i][j];
    }
}
    System.out.println("result matrix is");
    for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
            System.out.print(res[i][j]+" ");
        }
        System.out.println();
    }    
}
}  
}
