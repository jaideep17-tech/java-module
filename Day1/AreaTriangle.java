public class AreaTriangle {
    public static void main(String[] args) {
        Double a=Double.parseDouble(args[0]);
        Double b=Double.parseDouble(args[1]);
        Double c=Double.parseDouble(args[2]);

        if(a<=0 || b<=0 || c<=0){
            System.out.println("Invalid Input...");
        }
        else{
            double s=(a+b+c)/2;
            double area=Math.sqrt(s*(s-a)*(s-b)*(s-c));
            if(area>0)
            System.out.println("Area of Triangle is "+area);
            else
            System.out.println("Triangle not possible..");

        }
        
    }
}
