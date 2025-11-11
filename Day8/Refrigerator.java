public class Refrigerator extends Appliances {
                public Refrigerator(String brand, String power) {
                super(brand, power);
                }
        @Override
        void turnon() {
        System.out.println(getdetails());
            System.out.println("Refrigerator is turned on");
        }       
}
