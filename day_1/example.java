package day_1;
import java.util.Scanner;
public class example {
	
	void even_odd(int n) {
		if((n&1)==0) {
			System.out.println("even");
		}
		else {
			System.out.println("odd");
		}
	}
	
	public static void main(String[] args) {
		
		example ob1=new example();
		
		Scanner ob =new Scanner(System.in);
		
		System.out.println("Enter a no to check =");
		int n=ob.nextInt();
		
		ob1.even_odd(n);
	}

}
