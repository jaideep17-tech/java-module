public class Main2 {
    public static void main(String[] args) {
           Bankaccount1 b1 = new Bankaccount1(101, "Savings", 5000);
        Bankaccount1 b2 = new Bankaccount1(102, "Current", 10000);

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
