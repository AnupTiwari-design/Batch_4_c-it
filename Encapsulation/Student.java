package Encapsulation;

public class Student {
	private int age;
	private String name;
	Student(int age,String name){
		this.age=age;
		this.name=name;
	}
	public void setAge(int age) {
        if(age > 0) {
            this.age = age;
        }
    }

    public void setName(String name) {
        this.name = name;
    }
	
	void display() {
		System.out.println("name = "+name);
		System.out.println("age ="+age);
	}
	
	}


