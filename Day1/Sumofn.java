public class Sumofn {
    public static void main(String[] args) {
        int n=Integer.parseInt(args[0]);
        if(n<0){
            System.out.println("Invalid Input...");
        }
        else{
            int sum= (n*(n+1))/2;
            System.out.println(sum);
        }
    }
}
