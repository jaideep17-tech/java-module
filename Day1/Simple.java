class Simple{
	public static void main(String[] args) {
		int p=Integer.parseInt(args[0]);
		int t=Integer.parseInt(args[1]);
		float r=Float.parseFloat(args[2]);

		float interest=p*t*r/100;
		System.out.println("Simple Interest is "+interest);
	}

}