package weeklyassignment;

public class WAprogram5_UppercaseorLowercase {
	public static void main(String[] args) {
		
		//65-90->uppercase 97-122->lowercase
		
		char alpha = 'G';
		if(alpha>= 'A' && alpha<= 'Z') {
			System.out.println(alpha +" is an uppercase letter");
		}
		else if(alpha>= 'a' && alpha<= 'z') {
			System.out.println(alpha +" is an lowercase letter");
		}
		else {
			System.out.println(alpha +" is not an english alphabet");
		}
	}

}
