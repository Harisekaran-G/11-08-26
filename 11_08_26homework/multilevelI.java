public class A {
    void showA() {
        System.out.println("Class A");
    }
}

class B extends A {
    void showB() {
        System.out.println("Class B");
    }
}

class C extends B {
    void showC() {
        System.out.println("Class C");
    }
}

public class multilevelI {
    public static void main(String[] args) {

        C c = new C();

        c.showA();
        c.showB();
        c.showC();
    }
} 
    

