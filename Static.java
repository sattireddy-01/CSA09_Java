package Training;

public class Static {
	int a=1;
	static String teacher="satti";
	static {
		System.out.println("hey there");
}
	static void display() {
		System.out.println("hi broo");
	}
public static void main(String [] args) {
	Static obj =  new Static();
	obj.a=20;
	Static obj2=new Static();
	obj.a=30;
	System.out.println(obj.a);
	System.out.println(Static.teacher);
	Static.display();
		
}
}
