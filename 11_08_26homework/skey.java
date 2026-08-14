class A {

    A() {
        System.out.println("A constructor");
    }
}

class B extends A {

    B() {
        super();
        System.out.println("B constructor");
    }
}

public class skey {
    public static void main(String[] args) {

        B b = new B();
    }
}