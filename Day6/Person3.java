public class Person3 {
     private String name;
     private int age;    

     
      // Constructor with parametrs using this
        Person3(String name, int age){
            this.name=name;
            this.age=age;
        }

        //Method to display name ad age
        void display(){
            System.out.println(this.name+"name");
            System.out.println("age"+this.age);
        }

        //Method to compare age of two persons
             void compareAge(Person3 other){
                if(this.age>other.age){
                System.out.println(this.name+"is older than"+other.name);
                }  
                else if(this.age<other.age){
                System.out.println(other.name+"is older than"+this.name);
                }
                else{
                System.out.println(this.name+"and"+other.name+"are of same age");
                }
             }
        }
