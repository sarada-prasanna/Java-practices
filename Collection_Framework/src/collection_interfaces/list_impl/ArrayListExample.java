package collection_interfaces.list_impl;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		
		System.out.println(list);
		System.out.println(list.set(3, 80));
		System.out.println(list);
		
		List<Integer> list2 = new ArrayList<Integer>(list);
		System.out.println(list2);
		System.out.println("--------------------");
		System.out.println(list2.addAll(list));
		System.out.println(list);
		System.out.println(list2);
	}
}
