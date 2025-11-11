class Grading{
	public static void main(String[] args){
    int m1=Integer.parseInt(args[0]);
    int m2=Integer.parseInt(args[1]);
    int m3=Integer.parseInt(args[2]);
    if (m1<35||m2<35||m3<35){
    	System.out.println("Fail");
    	return;}

        int avg = (m1 + m2 + m3) / 3;
        int key = avg / 10;

        switch (key) {
            case 10:
            case 9: System.out.println("Grade: A"); break;
            case 8: System.out.println("Grade: B"); break;
            case 7: System.out.println("Grade: C"); break;
            case 6: System.out.println("Grade: D"); break;
            default: System.out.println("Grade: F");
        }
    }
}

