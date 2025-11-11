class IncomeTax {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Income");
            return;
        }

        double income = Double.parseDouble(args[0]);
        double tax = 0;

        if (income <= 250000) {
            tax = 0;
        } else if (income <= 500000) {
            tax = (income - 250000) * 0.05;
        } else if (income <= 1000000) {
            tax = (250000 * 0.05) + (income - 500000) * 0.20;
        } else {
            tax = (250000 * 0.05) + (500000 * 0.20) + (income - 1000000) * 0.30;
        }

        System.out.println("Annual Income: " + income);
        System.out.println("Income Tax Payable: " + tax);
    }
}


