package Training;

public class Primenum {
	public static void main(String args[]) {
		Checkisprime(1,100);

}
	public static void Checkisprime(int num1,int num2) {
		for(int i=2;i<=num2;i++) {
			int count=0;
		for(int j=1;j<=i;j++) {
			if(i%j==0) {
				count++;
			}
		}
			if(count==2) {
				System.out.println(i+" ");
			}
		}
	}
}

