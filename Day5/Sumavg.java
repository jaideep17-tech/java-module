class Sumavg{
	public static void main(String[] args){
	int[] arr={1,5,7,8,9,2,3,4};
	int n=arr.length;
	int sum=0;
	for(int i=0;i<n;i++){
	sum+=arr[i];
	}
	int avg=sum/n;
	System.out.println("sum of array:"+sum);
	System.out.println("Average of array:"+avg);
	}
}