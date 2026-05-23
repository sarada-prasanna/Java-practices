package collection_interfaces.list_impl;

import java.util.List;
import java.util.Vector;

public class VectorExample {
	public static void main(String[] args) {
		List<Integer> list = new Vector<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);
		
		System.out.println(list);
	}

}
