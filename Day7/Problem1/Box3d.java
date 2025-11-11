public class Box3d extends Box {

    Box3d(double length,double breadth,double height){
        super(length,breadth,height);
    }

    public double Volume(){
        return getlength()*getbreadth()*getheight();
        
    }

    
}
