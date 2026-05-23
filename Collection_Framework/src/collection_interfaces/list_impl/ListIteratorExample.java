package collection_interfaces.list_impl;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Vector;

public class ListIteratorExample {
	public static void main(String[] args) {
		
		ArrayList<Integer> list1 = new ArrayList<Integer>();
		Vector<Integer> list2 = new Vector<Integer>();
		LinkedList<Integer> list3 = new LinkedList<Integer>();
		
		list1.add(10); list2.add(10); list3.add(10);
		list1.add(20); list2.add(20); list3.add(20);
		list1.add(30); list2.add(30); list3.add(30);
		list1.add(40); list2.add(40); list3.add(40);
		list1.add(50); list2.add(50); list3.add(50);
		
		ListIterator<Integer> iterator1 = list1.listIterator();
		System.out.println(iterator1.nextIndex());//0
		System.out.println(iterator1.next());//10
		System.out.println(iterator1.hasNext());//true
		
		System.out.println(iterator1.previousIndex());//0
		System.out.println(iterator1.previous());//10
		System.out.println(iterator1.hasPrevious());//false
		
		ListIterator<Integer> iterator2 = list2.listIterator();
		System.out.println(iterator2.nextIndex());//0
		System.out.println(iterator2.next());//10
		System.out.println(iterator2.hasNext());//true
		
		System.out.println(iterator2.previousIndex());//0
		System.out.println(iterator2.previous());//10
		System.out.println(iterator2.hasPrevious());//false
		
		ListIterator<Integer> iterator3 = list3.listIterator();
		System.out.println(iterator3.nextIndex());//0
		System.out.println(iterator3.next());//10
		System.out.println(iterator3.hasNext());//true
		
		System.out.println(iterator3.previousIndex());//0
		System.out.println(iterator3.previous());//10
		System.out.println(iterator3.hasPrevious());//false
	}
}
