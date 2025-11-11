class Electricity{
	public static void main(String[] args){
	if (args.length != 1) {
            System.out.println("Usage: java ElectricityBill <units>");
            return;
        }

        int units = Integer.parseInt(args[0]);
        double bill = 0;
        switch(units/100){
            case 0: // 0–99 units
                bill = units * 5.0;
                break;
            case 1: // 100–199 units
                bill = 100 * 5.0 + (units - 100) * 6.0;
                break;
            case 2: // 200–299 units
                bill = 100 * 5.0 + 100 * 6.0 + (units - 200) * 7.0;
                break;
            default: // 300+ units
                bill = 100 * 5.0 + 100 * 6.0 + 100 * 7.0 + (units - 300) * 8.0;
        }

        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: ₹" + bill);
    }
}


        
	
