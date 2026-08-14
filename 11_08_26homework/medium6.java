class Employee {
    String name;
    int salary;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    int bonus;

    void total() {
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + (salary + bonus));
    }
}

public class medium6 {
    public static void main(String[] args) {

        Manager m = new Manager();

        m.name = "mario";
        m.salary = 30000;
        m.bonus = 5000;

        m.display();
        m.total();
    }
}