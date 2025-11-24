package constructor;

public class Student {
	
	int age;
	String name;
	
	Student(){
		System.out.println("default constructor");
	}
	
	Student(int age,String name){
	
		this.name=name;
		this.age=age;
	}
	void display() {
		System.out.println("Name ="+name+ " "+ "Age" +age);
	}
	public static void main(String[] args) {
		Student ob=new Student(23,"Anup");
		Student ob1=new Student(); 
		ob.display();
	}

}
