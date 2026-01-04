//abstract method example

abstract class Animal {
    abstract void makeSound();

    void sleep() {
        System.out.println("Sleeping...");
    }
}

class Cat extends Animal {
    void makeSound() {
        System.out.println("Meow");
    }
}

public class Main8 {
    public static void main(String[] args) {
        Cat c = new Cat();
        c.makeSound();
        c.sleep();
    }
}
