package Polymorphism;
public class Calculator {
	static void calci(int a,int b) {
		System.out.println(a+b);
		
	}
	
	static void calci(int a, double b) {
		System.out.println(a*b);
	}
	static void calci() {
		System.out.println(4/9);
	}
	public static void main(String[] args) {
		
		calci(3,9.0);
		calci();
		calci(3,5);
		
	}
	

}
