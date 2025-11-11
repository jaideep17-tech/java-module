public class Class3 extends Class2{
    
    private String Department;
    private int prj;

    void setData(String name,int age,String compname,int exp,String Department,int prj){
        super.setData(name,age,compname,exp);
        this.Department=Department;
        this.prj=prj;
    }
     void getData(){
        super.getData();
        System.out.println("Department: "+Department);
        System.out.println("Projects done: "+prj);
     }
    
}
