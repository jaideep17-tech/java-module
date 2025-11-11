public class Whashingmachine extends Appliances {
             public Whashingmachine(String brand, String power) {
               super(brand, power);
             }
    @Override
    void turnon() {
       System.out.println(getdetails());
         System.out.println("Whashing machine is turned on");
    }   
}
