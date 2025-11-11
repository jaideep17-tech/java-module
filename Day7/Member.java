public class Member {
    private String name;
    private int age;
    private String address;
    private int salary;    
    private long phno;

    public Member(String name,int age,String address,int salary,long phno){
          this.name=name;
          this.age=age;
          this.address=address;
          this.salary=salary;
          this.phno=phno;
    }
        void printsalary(){
            System.out.println("The slary of the member is"+salary);
        }
            void printdetails(){
                System.out.println("name is: "+name);
                System.out.println("age is: "+age);
                System.out.println("address is: "+address);
                System.out.println("phno is: "+phno);
            }
}
 

    
    

