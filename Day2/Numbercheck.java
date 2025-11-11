class Numbercheck{
    public static void main(String[] args){
    int n=Integer.parseInt(args[0]);
    if(n>0){
       System.out.println(n+"the given number is positive");
    }else if(n<0){
         System.out.println(n+"the given number is negative");
    }else{
         System.out.println(n+"the number is zero");
    }
    }
}