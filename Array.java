package Training;
import java.util.Scanner;

public class Array {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int[] marks=new int[5];
		for( int i=0;i<=marks.length-1;i++) {
			marks[i]=sc.nextInt();
		}
		for(int i=0;i<=marks.length-1;i++) {
			System.out.print(marks[i]+" ");
		}
		boolean[] n=new boolean[5];
		for(int i=0;i<=n.length-1;i++) {
			System.out.println(n[i]+" ");
		}
	}

}
