package dailyassignment;

public class DAprogram4_Factorial {

	public static void main(String[] args) {
		
		int fact = 1;
		int k = 1;
		while ( k<=7 ) 
		{
			if ( k <7 ) 
			{
				System.out.print( k + " * ");
			}
			else {
				System.out.print( k );
			}
			fact=fact * k;
			k++;
		}
		System.out.println("=" + fact);

	}

}
