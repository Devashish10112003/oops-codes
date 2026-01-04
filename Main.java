//simple oops code
class Car {
    String color;
    int speed;

    void accelerate() {
        System.out.println("Car is accelerating at " + speed + " km/h");
    }
}

public class Main {
    public static void main(String[] args) {
        Car car1 = new Car(); // creating object
        car1.color = "Red";
        car1.speed = 120;
        car1.accelerate();
    }
}
