public class Main1 {
    public static void main(String[] args) {
           Bankaccount b1 = new Bankaccount(101, "Savings", 5000);
        Bankaccount b2 = new Bankaccount(102, "Current", 10000);

        System.out.println("Initial Details:");
        b1.display();
        System.out.println();
        b2.display();

        System.out.println("\nTransactions:");
        b1.deposit(1500);
        b1.withdraw(2000);
        b2.withdraw(12000); // Should show error

        System.out.println("\nUpdated Details:");
        b1.display();
        System.out.println();
        b2.display();

    }
    
}
