package collection;

import java.util.ArrayList;

public class Main {
	
	public static void main(String[] args) {
		ArrayList<Person>list=new ArrayList<>();
		list.add(new Person(23,"Anu"));
		list.add(new Person(27,"Anup"));
		list.add(new Person(20,"Chetan"));
		list.add(new Person(23,"Aditya"));
		
		for(Person p:list) {
		System.out.println(p.age + " " +p.name);
		}
		
		
		
	}

}
