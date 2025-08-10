package Training;

public class Prime {
	public static void main(String args[]) {
		Isprime(5);
		
	}
	public static void Isprime(int num) {
		int count=0;
		for(int i=2;i<=num;i++) {
			if(num%i==0) {
				count++;
				
			}
		}
			if(count>2) {
				System.out.println("it is not prime");
			}
			else {
				System.out.println("is prime");
			}
			
				
				
		
	}

}
