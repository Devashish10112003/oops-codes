//interface example multiple inheritance

interface Vehicle {
    void start();
}

class Bike implements Vehicle {
    public void start() {
        System.out.println("Bike starts with a kick");
    }
}

public class Main7 {
    public static void main(String[] args) {
        Vehicle v = new Bike();
        v.start();
    }
}
