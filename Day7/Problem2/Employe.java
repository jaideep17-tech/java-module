public class Employe extends Person {
    private int empid;
    private double salary;

     //method overloading
    void setdata(int empid,double salary){
        this.empid=empid;
        this.salary=salary;
    }
    void setData(String name,int age,int empid,double salary){
        super.setData(name,age);
        this.empid=empid;
        this.salary=salary;
    }

    //method overriding
       void getData(){
        super.getData();
        System.out.println("empid is: "+empid);
        System.out.println("salary is: "+salary);
       }
    
}
