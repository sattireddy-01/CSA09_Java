package Training;
import java.util.ArrayList;

public class Collections {
	public static void main(String args[]) {
		ArrayList<Integer> al=new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(0,1);
		System.out.println("The ArrayList is"+al);
		System.out.println("Retrive position two: "+al.get(2));
		al.set(1, 100);
		System.out.println(al);
		System.out.println(al.remove(1));
		System.out.println("king:   "+al);
	}

}
