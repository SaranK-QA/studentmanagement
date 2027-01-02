package dailyassignment;

public class DAprogram5_Factors {
	
	public static void main( String [] args ) {
		
		int fact = 12;
		int count = 1;
		
		System.out.print( "Factors of 12: ");
		
		while ( count <= fact )
		{
			if ( fact % count == 0 )
			{
			if ( count < fact )
			{
				System.out.print( count + ", ");
			}
			else {
				System.out.print( count );
			}	
		}
			count++;
	    }
	}
}
