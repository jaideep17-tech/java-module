public class Ascii {
	public static void main(String[] args) {
		for(int i=65;i<=122;i++){
			if(i>90 && i<97)
				continue;
			System.out.println(i+" "+(char)i);
		}
		int t=256;
		System.out.println((char)t);
	}


}
