package Interface;

public class Dog implements Animal,Breed {
	
	public void makesound() {
		System.out.println("Dog Barks");
		
	}
	
	public void eat() {
		System.out.println("Bone");
		
	}
	public void breed_type() {
		System.out.println("Husky");
	}

}
