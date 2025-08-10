package Training;
import java.util.*;
import java.util.LinkedList;
public class Linkedlist {
	public static void main(String[] args) {
		LinkedList<String>l1=new LinkedList<>();
		l1.add("Zoho");
		l1.add("CTS");
		l1.add(2,"WIPRO");
		l1.addLast("TCS");
		l1.add("google");
		l1.add("google");
		l1.add("Harsha");
		l1.addFirst("HEXAWARE");
		l1.removeFirst();
		l1.removeLast();
		l1.removeFirstOccurrence("google");
		l1.removeLastOccurrence("google");
		System.out.println(l1);
		Iterator<String>itr=l1.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		}

}
