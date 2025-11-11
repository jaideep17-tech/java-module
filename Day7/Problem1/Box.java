public class Box {
    private double breadth;
    private double height;
    private double length;


    Box(double length,double breadth,double height){
        this.length=length;
        this.breadth=breadth;
        this.height=height;
    }
    public double getbreadth(){
        return breadth;
    }

    public double getheight(){
        return height;
    }

    public double getlength(){
        return length;
    }
       
    public double Surfacearea(){
        return 2*(length*breadth+length*height+breadth*height);
        
    }
   
    
}
