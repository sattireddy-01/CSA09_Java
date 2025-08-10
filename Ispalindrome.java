package Training;

public class Ispalindrome {
	public static void main(String args[]) {
		Ispalindrome(151);
}
	public static void Ispalindrome(int num) {
		int temp =num;
		int sum=0;
		while(temp>0) {
			int digit=temp%10;
			sum=sum*10+digit;
			temp=temp/10;
			}
		System.out.println("palindrome "+sum);
	}
	
}
