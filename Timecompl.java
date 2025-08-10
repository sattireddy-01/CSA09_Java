package Training;

import java.util.Scanner;

public class Timecompl {
	 public static void main(String args[]) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("enter number");
	        int n=sc.nextInt();//O(n) worst case
	        int c=0;
	        for(int i=1;i<=n;i++) {//1ms
	        	
	        	//O(n)=97times      c=2
	        	//O(n-1)=96times 2-97  c=1
	        	//O(n-2)=95times 2-96  c=0
	        	
	        	if(n%i==0) {
	        		c++;
	        	}
	        }
	        
	        if(c>2)//1ms
	        	System.out.print("not prime");
	        else
	        	System.out.print("prime");

	        }
	        

}
