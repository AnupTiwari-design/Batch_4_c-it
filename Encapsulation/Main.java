package Encapsulation;

public class Main {
	public static void main(String[] args) {
		
		Student ob=new Student(23,"Manjinath");
		ob.display();
		
		//ob.age = 36;     // ❌ not allowed (private)
		//ob.name = "Anup"; // ❌ not allowed (private)
		ob.setName("Anup");
		ob.setAge(28);
	}

}
