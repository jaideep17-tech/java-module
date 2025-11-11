import java.util.Scanner;
class ArraySearch{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	int[] arr=new int[100];
	for(int i=0;i<100;i++){
	arr[i]=(int)(Math.random()*100);
	System.out.print(" "+arr[i]);
	}
	System.out.println("Enter the element to search");
	int n=sc.nextInt();
    for(int i=0;i<100;i++){
    if(n==arr[i]){
    	System.out.println("Element at"+i+"index:");
     
    }

    
	}
    }
}