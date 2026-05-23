package collection_interfaces.list_impl;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class Example1 {
	public static void main(String[] args) {
		ArrayList<Integer> list1 = new ArrayList<Integer>();
		Vector<Integer> list2 = new Vector<Integer>();
		LinkedList<Integer> list3 = new LinkedList<Integer>();
		
		list1.add(10); list2.add(10); list3.add(10);
		list1.add(20); list2.add(20); list3.add(20);
		list1.add(30); list2.add(30); list3.add(30);
		list1.add(40); list2.add(40); list3.add(40);
		list1.add(50); list2.add(50); list3.add(50);
		
		System.out.println(list1);
		System.out.println(list2);
		System.out.println(list3);
	}

}
