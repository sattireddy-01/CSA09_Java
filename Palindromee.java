package Training;

public class Palindromee {

	public static void main(String[] args) {
		String s="did";
		int i=0;
		int j=s.length()-1;
		char[] sa= s.toCharArray();
		while(i<=j) {
			if(sa[i++]!=sa[j--]) {
				System.out.println("Not Palindrome");
				return;
			}
		}
		System.out.println("Palindrome");

	}

}
