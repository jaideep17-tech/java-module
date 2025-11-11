import java.util.Scanner;
class Student1{
  private  String name;
  private  int age;
  private  int GPA;
    
    void setData( String name, int age , int GPA){
        this.name=name;
        this.age=age;
        this.GPA=GPA;
    }
        void display(){
            System.out.println(name+"name");
            System.out.println(age+"age");
            System.out.println(GPA+"GPA");
        }
}       