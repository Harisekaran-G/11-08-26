public class Animal {
    void eat() {
        System.out.println("Animal eats");
    }

    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }

    void run() {
        System.out.println("Dog runs");
    }

    void fetch() {
        System.out.println("Dog fetches");
    }
}

public class hard15 {
    public static void main(String[] args) {

        Dog d = new Dog();

        Animal a = d;

        a.eat();
        a.sound();

        Dog x = (Dog) a;

        x.run();
        x.fetch();
    }
} 
    

