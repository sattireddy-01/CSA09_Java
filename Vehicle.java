package Training;

class Vehicle {
    void display() {
        System.out.println("HORNET");
    }
}

class Bike extends Vehicle {
    void display() {
        System.out.println("DELUXE");
    }
}

    public static void main(String[] args) {
        Vehicle a1 = new Vehicle();
        a1.display();  // Output: HORNET

        Bike b1 = new Bike();
        b1.display();  // Output: DELUXE

        Vehicle a2 = new Bike();
        a2.display();  // Output: DELUXE (because of method overriding)
    }

