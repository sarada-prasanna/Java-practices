package com.sg.classess;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.LinkedList;
import java.util.Vector;

public class CollectionClassess {
	public static void main(String[] args) {
		AbstractCollection<Integer> abstractCollection = new Vector<Integer>();
		System.out.println(abstractCollection);
		
		AbstractList<Integer> abstractList = new LinkedList<Integer>();
		System.out.println(abstractList);
		
		AbstractSequentialList<Integer> abstractSequentialList = new LinkedList<Integer>();
		System.out.println(abstractSequentialList);
	}
}
