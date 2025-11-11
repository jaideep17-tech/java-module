class Person{
    private String name;
    private int age;
    private String country;

       //default constructor
         Person(){

         }        
         
         //parameterized constructor
         Person(String name,int age,String country){
              this.name=name;
              this.age=age;
              this.country=country;
         }
             void display(){
                System.out.println(name+"name");
                System.out.println("age"+age);
                System.out.println("country"+country);    
             }
                public static void main(String[] args){
                        Person p1=new Person();
                        
                        Person p2=new Person("abc",21,"USA");

                        p1.display();
                        p2.display(); 
                }
}
