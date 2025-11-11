package prblm6;

public class Customer {
    String address;
    String name;
    long phone;
    int id;
    public Customer(String address, String name, long phone, int id) {
        this.address = address;
        this.name = name;
        this.phone = phone;  
        this.id = id;
    }
    public void display() {
        System.out.println("Customer Name: " + name);
        System.out.println("Customer ID: " + id);
        System.out.println("Customer Address: " + address);
        System.out.println("Customer Phone: " + phone);
    }
}
