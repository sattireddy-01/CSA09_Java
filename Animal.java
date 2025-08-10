package Training;
class Animal {
	void eat() {
		System.out.println("Animal eat ");
	}

}
class Mammal extends Animal{
	void walk() {
		System.out.println("Mammal walks");
	}
}
class Dog extends Mammal{
	void bark() {
		System.out.println("Dogs barks");
	}
}
public class Inheritence {
	public static void main(String[] args) {
		Dog d=new Dog();
		d.eat();
		d.walk();
		d.bark();
	}
}