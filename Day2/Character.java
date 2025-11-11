class Character{
	public static void main(String[] args){
	char ch=args[0].charAt(0);
	if(ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='I'||ch=='i'||ch=='o'||ch=='O'||ch=='u'||ch=='U'){
	   System.out.println(ch+"is an vowel");
	  }else{
	      System.out.println(ch+"it is an consonant");
	  }	
	}
}