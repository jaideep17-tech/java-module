class Calculator{
	public static void main(String[] args){
	int a=Integer.parseInt(args[0]);
	char op=args[1].charAt(0);
	int b=Integer.parseInt(args[2]);

	switch(op){
	 case '+':
	      System.out.println("Result"+(a+b));
	      break;
	 case '-':
	       System.out.println("Result"+(a-b));
	       break;
	 case '*':
	        System.out.println("Result"+(a*b));
	         break;
	case '/':
	       if (b!=0){
	       System.out.println("Result"+(a/b));
	       }else{
	       System.out.println("it is undefined");
	       }
	       break;
	case '%':
	        if (b!=0){
	        System.out.println("Result"+(a%b));
	        }
	      else{
	         System.out.println("it is undefined");
	}break;
	default:
                System.out.println("Invalid operator. Use +, -, *, /, or %");

	}
}
}
