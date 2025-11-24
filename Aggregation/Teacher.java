package Aggregation;

public class Teacher {
	
	String name;
	Student s;
	Teacher(String name,Student s){
		this.name=name;
		this.s=s;
		
	}
	void showteacher() {
		System.out.println("Teacher name "+name);
		s.showStudent();
	}

}
