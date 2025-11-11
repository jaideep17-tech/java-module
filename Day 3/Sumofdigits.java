class Sumofdigits{
	public static void main(String[] args){
		  if (args.length != 1) {
            System.out.println("Usage: java SumOfDigits <number>");
            return;
        }


	int num=Integer.parseInt(args[0]);
	int sum=0;
	while(num!=0){
	sum+=num%10;
	num/=10;
	}
	System.out.println("sum of digits"+sum);
	}
}