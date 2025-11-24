package Interface;

public interface Animal {
	
	public void makesound();
	
	public void eat();
	
	default void display() {
		System.out.println("Properties of animal");
	}

}
