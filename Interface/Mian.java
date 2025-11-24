package Interface;

public class Mian {
	public static void main(String[] args) {
		
		Animal a=new Dog();
		
		Breed ob1=new Dog();
		Animal ob=new Lion();
		
		a.eat();
		a.display();
		a.makesound();
		ob1.breed_type();
		
		
		ob.eat();
		ob.makesound();
		
		
	}

}
