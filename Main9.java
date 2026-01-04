//multiple polymorphism 

interface Payment {
    void pay();
}

abstract class User {
    String name;
    User(String name) { this.name = name; }
}

class Customer extends User implements Payment {
    Customer(String name) { super(name); }

    public void pay() {
        System.out.println(name + " is paying via UPI");
    }
}

public class Main9 {
    public static void main(String[] args) {
        Customer c = new Customer("Devashish");
        c.pay();
    }
}
