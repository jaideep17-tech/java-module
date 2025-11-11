import java.util.Scanner;
class Student{
    String name;
    int age;
    int rollno;
    
    void setData( String name, int age , int rollno){
        this.name=name;
        this.age=age;
        this.rollno=rollno;
    }
        void display(){
            System.out.println(name+"name");
            System.out.println(age+"age");
            System.out.println(rollno+"rollno");
        }
           
              public static void main(String[] args){
                    Scanner sc=new Scanner(System.in);
                    Student s1=new Student(); 
                    s1.setData("abc",21,101);
                    s1.display();
                    




                    System.out.println("Eneter the name");
                    String name=sc.nextLine();
                    System.out.println("Enter the age");
                    int age = sc.nextInt();
                    System.out.println("Enter the rollno");
                    int rollno = sc.nextInt();
                    Student s2=new Student();
                    s2.setData(name,age,rollno);
                    s2.display();
                    sc.close();
              }


}