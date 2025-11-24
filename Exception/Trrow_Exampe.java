package Exception;

public class Trrow_Exampe {
	
	public static void main(String[] args) {
		int age=10;

      if (age < 18) {
    	  	throw new ArithmeticException("Not eligible"
  		+ " for voting");
        }

        System.out.println("You can vote");
		
	}

}
