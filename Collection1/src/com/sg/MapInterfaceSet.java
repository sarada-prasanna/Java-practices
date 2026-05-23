package com.sg;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.WeakHashMap;

public class MapInterfaceSet {
	public static void main(String[] args) {
		Map<String, String> map1 = new HashMap<String, String>();
		System.out.println(map1);
		
		Map<String, String> map2 = new Hashtable<String, String>();
		System.out.println(map2);
		
		Map<String, String> map3 = new IdentityHashMap<String, String>();
		System.out.println(map3);
		
		Map<String, String> map4 = new WeakHashMap<String, String>();
		System.out.println(map4);
	}
}
