package Training;

public interface Inheritance {
	void start() {
		System.out.println("vehicel start");
	}

}
class car extends Inheritance{
	void drive() {
		System.out.println("car is driving ");
	}
}

