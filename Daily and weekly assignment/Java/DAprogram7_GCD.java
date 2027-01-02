package dailyassignment;

public class DAprogram7_GCD {

	public static void main(String[] args) {
		
		int fNum = 24;
		int sNum = 36;
		
		System.out.println("Enter first number: " + fNum);
		System.out.println("Enter second number: " + sNum);
		
		int count = 1;
		int gcd = 1;
		
		while (count <= fNum)
		{
			if (fNum % count ==0 && sNum % count ==0)
			{
				gcd = count;
			}
			count++;
		}
		System.out.println("GCD = " + gcd);

	}

}
