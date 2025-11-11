public class Compound {
    public static void main(String[] args) {
        int p=Integer.parseInt(args[0]);
        float t=Float.parseFloat(args[1]);
        double r=Double.parseDouble(args[2]);
        int n=Integer.parseInt(args[3]);

        r=r/100;
        double amount = p* Math.pow(1+(r/n),n*t);
        double interest =amount-p;
        System.out.println("Amount is "+amount);
        System.out.println("Compound interest is "+interest);

    }
    
}
