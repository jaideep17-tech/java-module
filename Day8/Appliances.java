public abstract class Appliances {

private String brand;
private String power;

  public Appliances(String brand, String power) {
        this.brand = brand;
        this.power = power;
    }
 public String getdetails() {
        return "Brand: " + brand + ", Power: " + power;
    }
 abstract void turnon();
    
}
