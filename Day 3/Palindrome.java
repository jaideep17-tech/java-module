class Palindrome{
public static void main(String[] args){
	int num=Integer.parseInt(args[0]);
	int original=num;
	int rev=0;
	while(num!=0){
	int digit=num%10;
	rev=rev*10+digit;
	num/=10;
	}if(original==rev){
	System.out.println("the given digit is palindrome"+original);
	}else{
	System.out.println("the given digit is not a palindrome"+original);
	}
}
}