class Circle{
	public static void main(String[] args) {
		double piValue=Math.PI;
		double r=Double.parseDouble(args[0]);
		double area=piValue*r*r;
		System.out.println("Area of Circle is "+area);
	}
}