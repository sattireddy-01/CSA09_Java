package Training;

public class Recursion {
	public static void main(String args[]) {
		printNum(1);
		
	}
	public static void printNum(int num) {
		if(num==4) {
			return;
		}
		System.out.println("number "+num);
		num=num+1;
		printNum(num);
	}
}
