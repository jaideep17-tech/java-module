public class Prime {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java Prime <number>");
            return;
        }

        int num = Integer.parseInt(args[0]);
        boolean isPrime = true;

        if (num <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime)
            System.out.println("It is a prime number: " + num);
        else
            System.out.println("It is not a prime number: " + num);
    }
}
