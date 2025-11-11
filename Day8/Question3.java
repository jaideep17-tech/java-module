public class Question3 {
  public static void main(String[] args) {
    Refrigerator r=new Refrigerator("LG","200W");
    r.turnon();

    Microwave m=new Microwave("Samsung","300W");
    m.turnon();

    Whashingmachine w=new Whashingmachine("Bosch","500W");
    w.turnon();
  }   
}
