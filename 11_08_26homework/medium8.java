class Person {
    String name;
    int age;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int roll;

    void displayStudent() {
        super.display();

        System.out.println("Roll No: " + roll);
    }
}

public class medium8 {
    public static void main(String[] args) {

        Student s = new Student();

        s.name = "mario";
        s.age = 20;
        s.roll = 101;

        s.displayStudent();
    }
}