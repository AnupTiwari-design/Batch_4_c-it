package Inheritance;

public class Puppy extends Aniaml {
	void print1() {
		System.out.println("calling puppy class");
	}
	public static void main(String[] args) {
		Puppy ob=new Puppy();
		ob.display();
	
		ob.print1();
		
		Dog ob1=new Dog();
		ob1.print();
		ob.display();
	}
	

}
