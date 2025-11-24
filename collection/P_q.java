package collection;

import java.util.Collections;
import java.util.PriorityQueue;

public class P_q {
	public static void main(String[] args) {
		PriorityQueue<Integer> p=new 
				PriorityQueue<>
		(Collections.reverseOrder());
		p.add(20);
		p.add(5);
		p.add(15);
		p.add(10);
	
		System.out.println(p.peek());
		
		for(int x:p) {
			System.out.println(x);
		}

	}}
