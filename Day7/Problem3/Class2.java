public class Class2 extends Class1 {
    private String compname;
    private int exp;

    void setData(String name,int age,String compname,int exp){
        super.setData(name,age);
        this.compname=compname;
        this.exp=exp;

    }
    void getData(){
        super.getData();
        System.out.println("Company name: "+compname);
        System.out.println("Experience: "+exp);
    }
    
}
