package Composition;

public class car {
	
	Engine e;
	car(){
		e=new Engine();
	}
	 void drive() {
	        e.start();
	        System.out.println("Car is driving");
	    }
	 public static void main(String[] args) {
		car ob=new car();
		ob.drive();
	}

}
