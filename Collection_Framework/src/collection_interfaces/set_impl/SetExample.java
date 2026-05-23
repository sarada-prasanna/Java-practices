package collection_interfaces.set_impl;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class SetExample {
	public static void main(String[] args) {
		Set<Integer> set = new HashSet<Integer>();
		set.add(10);
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(30);
		set.add(30);
		set.add(40);
		set.add(50);
		System.out.println(set);
		
		Set<Integer> set2 = new HashSet<Integer>(set);
		System.out.println(set2);
		
		HashSet<Integer> hashSet = new HashSet<Integer>(set2);
		System.out.println(hashSet);
		
		Set<Integer> set3 = new LinkedHashSet<Integer>(set2);
		System.out.println(set3);
		
		LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
		linkedHashSet.add(30);
		linkedHashSet.add(30);
		linkedHashSet.add(20);
		linkedHashSet.add(20);
		linkedHashSet.add(10);
		System.out.println(linkedHashSet);
	}
}
