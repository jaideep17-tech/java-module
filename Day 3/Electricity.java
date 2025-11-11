public class ElectricityBill {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java ElectricityBill <units>");
            return;
        }

        int units = Integer.parseInt(args[0]);
        double bill = 0;

        if (units <= 100) {
            bill = units * 5.0;
        } else if (units <= 200) {
            bill = 100 * 5.0 + (units - 100) * 6.0;
        } else if (units <= 300) {
            bill = 100 * 5.0 + 100 * 6.0 + (units - 200) * 7.0;
        } else {
            bill = 100 * 5.0 + 100 * 6.0 + 100 * 7.0 + (units - 300) * 8.0;
        }

        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: ₹" + bill);
    }
}