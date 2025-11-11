class Grade{
	public static void main(String[] args){
    int m1=Integer.parseInt(args[0]);
    int m2=Integer.parseInt(args[1]);
    int m3=Integer.parseInt(args[2]);
    if (m1<35||m2<35||m3<35){
    	System.out.println("Fail");
    	return;
    }
   int total=m1+m2+m3;
    double percentage=total/3;
    if(percentage>=90){
    System.out.println("A");
    }else if(percentage>=80){
    System.out.println("B");
    }else if(percentage>=70){
    System.out.println("C");
	}else if(percentage>=60){
	System.out.println("D");

	}else {
	System.out.println("Fail");
	}
	}
}