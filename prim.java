package Training;

import java.util.Scanner;

public class Prim {
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int [] arr=new int[n];
		for(int i=0;i<=n-1;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<=n;i++) {
			int fact=0;
			for(int j=1;j<=arr[i];j++) {
				if(arr[i]%j==0) {
					fact++;
				}
			}
			if(fact==2) {
		}
		

}
}
