package com.sg;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Stack;
import java.util.Vector;

public class CollectionTest {
	public static void main(String[] args) {
		Collection<Integer> collection1 = new Stack<Integer>();
		Collection<Integer> collection2 = new Vector<Integer>();
		Collection<Integer> collection3 = new ArrayList<Integer>();
		Collection<Integer> collection4 = new LinkedList<Integer>();
		Collection<Integer> collection5 = new LinkedHashSet<Integer>();
		Collection<Integer> collection6 = new HashSet<Integer>();
		Collection<Integer> collection7 = new PriorityQueue<Integer>();
		Collection<Integer> collection8 = new ArrayDeque<Integer>();
		
		System.out.println(collection1.equals(collection2));
		System.out.println(collection1.equals(collection3));
		System.out.println(collection1.equals(collection4));
		
		System.out.println(collection1.equals(collection5));
		System.out.println(collection1.equals(collection6));
		System.out.println(collection1.equals(collection7));
		System.out.println(collection1.equals(collection8));
		
		Stack<Integer> stack = new Stack<Integer>();
		Vector<Integer> vector = new Vector<Integer>();
		ArrayList<Integer> arrayList = new ArrayList<Integer>();
		LinkedList<Integer> linkedList = new LinkedList<Integer>();
		LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
		HashSet<Integer> hashSet = new HashSet<Integer>();
		PriorityQueue<Integer> priorityQueue = new PriorityQueue<Integer>();
		ArrayDeque<Integer> arrayDeque = new ArrayDeque<Integer>();
		
		System.out.println(stack+" "+vector+" "+arrayList+" "+linkedList+" "+linkedHashSet+" "+hashSet+" "+priorityQueue+" "+arrayDeque);
	}
	
}
