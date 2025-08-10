package Training;
import java.util.ArrayList;

public class Twoarraylis{
	public static void main(String args[]) {
		ArrayList<Integer> l1=new ArrayList<>();
		ArrayList<Integer> l2=new ArrayList<>();
		l1.add(10);
		l1.add(20);
		l2.add(40);
		l2.add(90);
		System.out.println(l1);
		System.out.println(l2);
		l1.addAll(l2);
		System.out.println(l1);
		ArrayList<Integer> l3=new ArrayList<>(l1);
		System.out.println("l3 value "+l3);
		System.out.println("it contains 20: "+l3.contains(20));
		l1.removeAll(l2);
		System.out.println("  fad"+l1);
		//substring(8);
		//substring(0,7);
		System.out.println(l3.subList(0,3));
		System.out.println(l2.isEmpty());
	}
}

