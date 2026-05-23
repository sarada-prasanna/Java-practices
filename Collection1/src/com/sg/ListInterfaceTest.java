package com.sg;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArrayList;


public class ListInterfaceTest {
	public static void main(String[] args) {
		List<Integer> list1 = new ArrayList<Integer>();
		List<Integer> list2 = new CopyOnWriteArrayList<Integer>();
		List<Integer> list3 = new LinkedList<Integer>();
		List<Integer> list4 = new Vector<Integer>();
		List<Integer> list5 = new Stack<Integer>();
		
		list1.add(10); list1.add(20); list1.add(30); list1.add(40); list1.add(50);
		System.out.println(list1);
		
		list2.add(10); list2.add(20); list2.add(30); list2.add(40); list2.add(50);
		System.out.println(list2);
		
		list3.add(10); list3.add(20); list3.add(30); list3.add(40); list3.add(50);
		System.out.println(list3);
		
		list4.add(10); list4.add(20); list4.add(30); list4.add(40); list4.add(50);
		System.out.println(list4);
		
		list5.add(10); list5.add(20); list5.add(30); list5.add(40); list5.add(50);
		System.out.println(list5);
		
	}
}
