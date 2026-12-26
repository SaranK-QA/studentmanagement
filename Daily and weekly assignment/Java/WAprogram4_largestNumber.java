package weeklyassignment;

public class WAprogram4_largestNumber {
	
	public static void main(String[] args) {
		
		//Do with && 
		int fNumber= 25;
		int sNumber= 48;
		int tNumber= 36;
		if(fNumber>=sNumber && fNumber>=tNumber) {
			System.out.println("Largest number:"+ fNumber);
		}
		else if(sNumber>=fNumber && sNumber>=tNumber) {
			System.out.println("Largest number:"+ sNumber);
		}
		else {
			System.out.println("Largest number:"+ tNumber);
		}
	}
}
