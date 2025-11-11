class Person{
    String name;
    int age;
    String country;

       void setData(String name,int age,String country){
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
                        p1.setData("xyz",22,"India");
                        p1.display();

                }
}
