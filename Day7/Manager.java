public class Manager extends Member {
    private String dept;
    private String spec;

    public Manager(String name,int age,String address,int salary,long phno,String dept,String spec){
        super(name,age,address,salary,phno);
        this.dept=dept;
        this.spec=spec;
    }
       void printdetails(){
        super.printsalary();
        super.printdetails();
        System.out.println("department is"+dept);
        System.out.println("specalization is"+spec);
       }
     
    
}
