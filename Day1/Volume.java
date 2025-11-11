public class Volume {
    public static void main(String[] args) {
        double r = Double.parseDouble(args[0]);
        double pi=Math.PI;
        double volume;
        double r3=pi*Math.pow(r,3);
        volume= (4.0/3.0)*pi*Math.pow(r,3);
        System.out.println("Volume of Sphere is "+volume);
    }
    
}
