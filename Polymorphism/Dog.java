package Polymorphism;

public class Dog extends Animal {
	
	void display() {
		System.out.println("hi");
	}
	public static void main(String[] args) {
		Dog ob=new Dog();
		ob.display();
	}

}
