package dailyassignment;

public class DAprogram6_Cal_Switchcase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int fNum = 20;
		int sNum = 6;
		char operator = '%';
		
		switch(operator)
		{
		case '+': System.out.println("Result: "+(fNum+sNum));break;
		case '-': System.out.println("Result: "+(fNum-sNum));break;
		case '*': System.out.println("Result: "+(fNum*sNum));break;
		case '/': System.out.println("Result: "+(fNum/sNum));break;
		case '%': System.out.println("Result: "+(fNum%sNum));break;
		default : System.out.println("Result: Invalid operator");
		}
										
	}

}
