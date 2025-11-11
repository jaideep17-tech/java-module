package prblm5;

import java.util.Scanner;

public class NestedTryExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Outer try block
            try {
                // First nested try block: Division
                System.out.print("Enter numerator: ");
                int numerator = sc.nextInt();
                System.out.print("Enter denominator: ");
                int denominator = sc.nextInt();

                int result = numerator / denominator;
                System.out.println("Result of division: " + result);
            } catch (ArithmeticException ae) {
                System.out.println("Error: Cannot divide by zero.");
            }

            try {
                // Second nested try block: Array access
                System.out.print("Enter size of array: ");
                int size = sc.nextInt();
                int[] arr = new int[size];

                System.out.println("Enter " + size + " elements:");
                for (int i = 0; i < size; i++) {
                    arr[i] = sc.nextInt();
                }

                // Intentionally accessing out-of-bounds index
                System.out.println("Accessing element at index " + size + ": " + arr[size]);
            } catch (ArrayIndexOutOfBoundsException aioobe) {
                System.out.println("Error: Array index is out of bounds.");
            }

        } finally {
            System.out.println("Operation complete.");
            sc.close();
        }
    }
}

