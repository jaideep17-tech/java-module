class Income{
	public static void main(String[] args){
	        if (args.length != 1) {
            System.out.println("Income");
            return;
        }

        double income = Double.parseDouble(args[0]);
        double tax = 0;

          int slab = (int) income / 100000;

        switch (slab) {
            case 0: case 1: case 2:
                tax = 0;
                break;
            case 3: case 4: case 5:
                tax = (income - 250000) * 0.05;
                break;
            case 6: case 7: case 8: case 9:
                tax = 12500 + (income - 500000) * 0.20;
                break;
            default:
                tax = 12500 + 100000 + (income - 1000000) * 0.30;
            }

        System.out.println("Annual Income: " + income);
        System.out.println("Income Tax Payable: " + tax);
    
	}
}