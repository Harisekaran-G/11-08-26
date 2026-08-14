class A {
    void showA() {
        System.out.println("Class A");
    }
}

class B extends A {
    void showB() {
        System.out.println("Class B");
    }
}

public class singleI {
    public static void main(String[] args) {

        B b = new B();

        b.showA();
        b.showB();
    }
}