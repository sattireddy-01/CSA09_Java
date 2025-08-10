package Training;

public class Person1 {
    Person1(String name) {
        System.out.println("Person name: " + name);
    }
}

class Employee2 extends Person1 {
    Employee2(String name) {
        super(name); // Call to Person1 constructor
        System.out.println("Employee Constructor");
    }
}

private class Superconstructorexample {
    public static void main(String[] args) {
        Employee2 e1 = new Employee2("John");
    }
}
