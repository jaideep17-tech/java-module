public class Pr35 {
    public static void main(String[] args) {
        int num = Integer.parseInt(args[0]);
        int i = 1;
        while(i*i <= num) {
            if(i*i == num) {
                System.out.println("The given number is a perfect square.");
                return;
            }
            i++;
        }
        System.out.println("The given number is not a perfect square.");
    }
}
