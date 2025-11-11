import java.util.Scanner;
class Minmax{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	int[] arr;
	arr=new int[5];
	System.out.println("Enter 5 elemnts");
	for(int i=0;i<5;i++){
    arr[i]=sc.nextInt();
	}
	int min=arr[0],max=arr[0];
	for(int i=1;i<5;i++){
	 if(min>arr[i]){
	 min=arr[i];
	 }
	 if(max<arr[i]){
	 max=arr[i];
	 }
	 
	}
	System.out.println("Min is "+min);
	 System.out.println("Max is "+max);

	}
}