package Training;

public class ParkingScenario {
	public static void main(String args[]) {
		int n1=50;
		int n2=100;
		int n3=140;
		int n4=180;
		int total=180;
		int input =120;
		if(input<n1) {
			System.out.println("B1");
		}else if(input <n2 ){
			System.out.println("B2");
		}else if(input <n3){
			System.out.println("B3");
		}else if(input < n4){
			System.out.println("B4");
			
		}else{
			System.out.println(" Exit");
		}
	}

}
