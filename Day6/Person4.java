public class Person4 {
    String name;
    int age;
    Address address; // Composition: Person has an Address

    void setData(String name, int age, Address address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        if (address != null) {
            System.out.println("Address:");
            address.display();
        } else {
            System.out.println("No address provided.");
        }
    }
}
