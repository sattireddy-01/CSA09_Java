package Training;

public class Scenario {
public static void main(String args[]) {
	//System.out.println("For Taxi Fare");
	int tax_fare=20;
	int charge=50;
	int dist =10;
	int perliter=60;
	int milage=10;
	int salary=200;
	int tax=50+(dist-3)*tax_fare;
	int fuel=dist/milage;
	int cost=perliter*fuel;
	int audio=salary+cost;
	System.out.println("Taxi: "+tax);
	System.out.println("Audio: "+audio);
	if(audio<tax) {
		System.out.println("Audio is minimum fare");
	}else {
		System.out.println("Taxi is miminum fare");
	}

}
}
