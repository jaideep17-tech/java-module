public class Main {
    public static void main(String[] args) {
        Person3 p1=new Person3( "John", 30);
        Person3 p2=new Person3("Alice", 25);

        p1.display();
        System.out.println("person 1");
        p2.display();
        System.out.println("person 2");
        p1.compareAge(p2);
        System.out.println("comparing age of two persons");
        
        
    }
    
}
