public class Person {
    private String name;
    private int age;

    void setData(String name){
        this.name=name;
        this.age=0;

    }

   void setData(String name,int age){
    this.name=name;
    this.age=age;
   }

      void getdisp(){
        System.out.println("name is: "+name);
        System.out.println("age is: "+age);
      }
       void getData(){
        System.out.println("name is: "+name);
        System.out.println("age is: "+age);
       } 
    
}
