package Inheritance;

public class Teacher {
	
	String name;
	Student s;
	Teacher(String name,Student s){
		this.name=name;
		this.s=s;
	}
	void display() {
		System.out.println("Teacher Name"+name);
		System.out.println("Student name"+s.name);
		
	}
	public static void main(String[] args) {
		
		Student ob=new Student("Anup");
		Teacher ob1=new Teacher("Anurag",ob);
		ob1.display();
	}

}
