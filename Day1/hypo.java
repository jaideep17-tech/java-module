class Hypo{
	public static void main(String[] args) {
		
		double a=Double.parseDouble(args[0]);
		double b=Double.parseDouble(args[1]);
		double temp=a*a + b*b;
		double res=Math.sqrt(temp);
		System.out.println("Hypotenuse of the right triangle is "+res);
	}
}