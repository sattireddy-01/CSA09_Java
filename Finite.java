package Training;

class Animal {
	void sound() {
		System.out.println("ANIMALS MAKE SOUNDS");
	}
}
class Dog  extends animal{
	void sound() {
		System.out.println("dog Barks ");
	}
}
public class Finite{
public static void main(String args[]) {
	Dog a1=new Dog();
	a1.sound();
    }
}
