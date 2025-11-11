public class Circle1 implements Colour {
    private double radius;

    public Circle1(double radius) {
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void fillColour(String colour) {
        System.out.println("Filling colour in Circle: " + colour);
    }
}

