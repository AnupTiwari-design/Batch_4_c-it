package collection;
import java.util.ArrayList;
public class Array_list {
	public static void main(String[] args) {
		
		ArrayList<Integer>list =new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(10);
		list.add(20);
		list.add(30);
		
		System.out.println(list);
		
		System.out.println(list.get(1)); // index 1
		
		//update elemnt
		list.set(1, 100); 
		System.out.println(list);
		
		list.remove(0);   // remove by index
		
		System.out.println(list.size());
		
		for (int i = 0; i < list.size(); i++) {
		    System.out.println(list.get(i));
		}
		
		for(int i:list) {
			System.out.println(i);
		}
		
		list.clear();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
