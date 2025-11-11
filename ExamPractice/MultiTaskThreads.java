

public class MultiTaskThreads {
    public static void main(String[] args) {
        Thread primeThread = new Thread(new PrimeNumberGenerator());
        Thread squareThread = new Thread(new SquareCalculator());
        Thread multiplesThread = new Thread(new MultiplesOfFiveFinder());

        primeThread.start();
        squareThread.start();
        multiplesThread.start();
    }
}

// A. Prime Number Generator Thread
class PrimeNumberGenerator implements Runnable {
    public void run() {
        Random rand = new Random();
        int limit = rand.nextInt(899) + 101; // 101 to 999
        List<Integer> primes = new ArrayList<>();
        int sum = 0;

        for (int i = 2; i <= limit; i++) {
            if (isPrime(i)) {
                primes.add(i);
                sum += i;
            }
        }

        System.out.println("🔢 Prime Number Generator:");
        System.out.println("Generated limit: " + limit);
        System.out.println("Primes: " + primes);
        System.out.println("Sum of primes: " + sum);
    }

    private boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) return false;
        return true;
    }
}

// B. Square Calculator Thread
class SquareCalculator implements Runnable {
    public void run() {
        Random rand = new Random();
        int limit = rand.nextInt(89) + 11; // 11 to 99

        System.out.println("\n🟦 Square Calculator:");
        System.out.println("Generated limit: " + limit);
        for (int i = 1; i <= limit; i++) {
            System.out.println(i + "^2 = " + (i * i));
        }
    }
}

// C. Multiples of 5 Finder Thread
class MultiplesOfFiveFinder implements Runnable {
    public void run() {
        Random rand = new Random();
        List<Integer> numbers = new ArrayList<>();
        List<Integer> multiplesOfFive = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            int num = rand.nextInt(500) + 1;
            numbers.add(num);
            if (num % 5 == 0) {
                multiplesOfFive.add(num);
            }
        }

        System.out.println("\n🧮 Multiples of 5 Finder:");
        System.out.println("Generated numbers: " + numbers);
        System.out.println("Multiples of 5: " + multiplesOfFive);
    }
}


