class Temperature{
	public static void main(String[] args) {
		int c=Integer.parseInt(args[0]);
		System.out.println("Give temperature is "+c+" Celsius");
		int f=(c*9/5)+32;
		System.out.println("Converted temperature is "+f+" Fahrenheit");
	}
}