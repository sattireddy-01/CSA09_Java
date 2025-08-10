package Training;
import java.util.*;
import java.util.Arrays;

public class Anagram {
	public static void main(String args[]) {
		String s1="tab";
		String s2="bat";
		char C1[]=s1.toCharArray();
		char C2[]=s2.toCharArray();
		if(C1.length!=C2.length) {
			
			System.out.println("Not Anagram");
			System.exit(0);
		}
		Arrays.sort(C1);
		Arrays.sort(C2);
		for(int i=0;i<C1.length;i++) {
			if(C1[i]!=C2[i]) {
				System.out.println("Not Anagram");
				System.exit(0);
			}
		}
		System.out.println("Anagram");
			
		
	}

}
