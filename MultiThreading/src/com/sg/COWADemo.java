package com.sg;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class COWADemo {
	public static void main(String[] args) {
		
	}
}
class Simulation{
	private final List<Integer> list;
	public Simulation(){
		list = new CopyOnWriteArrayList<>();
		list.addAll(Arrays.asList(0,0,0,0,0,0,0,0));
	}
	
	public void simulate() {
		
	}
}
class ReadTask implements Runnable{
	private final List<Integer> list;
	
	public ReadTask(List<Integer> list) {
		this.list = list;
	}
	@Override
	public void run() {
		while(true) {
			try{
				Thread.sleep(1000);
			}catch (Exception e) {
				throw new RuntimeException(e);
			}
			System.out.println(list);
		}
	}
}

