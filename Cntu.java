package Training;
import java.util.Scanner;
public class Cntu {
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		char[] arr=new char[n];
		for(int i=0;i<=n-1;i++) {
			arr[i]=sc.next().charAt(0);
		}
		for(int i=0;i<=n-1;i++) {
			System.out.println((int)arr[i]+" ");
		}
		
		
}
}
