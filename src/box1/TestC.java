package box1;


public class TestC {
	public static void main(String[] args) {
		int num = 3;
		boolean isPrime = true;
		
		if(num <= 1) {
			isPrime = false;
		}
		
		for(int i = 2; i<=Math.sqrt(num); i++) {
			if(num % i == 0) {
				isPrime = false;
				break;
			}
		}
		
		if(isPrime) {
			System.out.println("prime hai");
		} else {
			System.out.println("prime nahi hai");
		}
	}
}
