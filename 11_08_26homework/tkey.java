public class A {

    A() {
        this(10);
        System.out.println("Default constructor");
    }

    A(int x) {
        System.out.println("Number: " + x);
    }
}

public class tkey {
    public static void main(String[] args) {

        A a = new A();
    }
} 
 

