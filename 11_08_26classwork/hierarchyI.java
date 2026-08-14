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

class C extends A {
    void showC() {
        System.out.println("Class C");
    }
}

public class hierarchyI {
    public static void main(String[] args) {

        B b = new B();
        b.showA();
        b.showB();

        C c = new C();
        c.showA();
        c.showC();
    }
}