class Rectangle{
	public static void main(String[] args) {
		int length=Integer.parseInt(args[0]);
		int breadth=Integer.parseInt(args[1]);
		if(length<=0 || breadth<=0)
			System.out.println("Rectangle cannot be created.");
		else{
			int area = length*breadth;
			System.out.println("Area of Rectangle is "+area);
		}

	}
}