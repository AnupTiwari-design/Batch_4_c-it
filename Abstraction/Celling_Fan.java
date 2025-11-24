package Abstraction;

public class Celling_Fan extends Fan{
	
	public void on()
	{
		System.out.println("Turning on");
	}
	
	public void off() {
		
		System.out.println("TURNING OFF");
		
	}
	public static void main(String[] args) {
		Celling_Fan ob=new Celling_Fan();
		ob.display();
		ob.on();
		ob.off();
		
		Fan ob1=new Celling_Fan();
		ob1.display();
		ob1.off();
		ob1.on();
	}

}
