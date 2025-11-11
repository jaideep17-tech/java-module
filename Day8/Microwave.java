public class Microwave extends Appliances {
             public Microwave(String brand, String power) {
               super(brand, power);
             }
    @Override
    void turnon() {
       System.out.println(getdetails());
         System.out.println("Microwave is turned on");
    }
    
}
