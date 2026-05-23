package collection_interfaces.queues_impl;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class DequeExample {
	public static void main(String[] args) {
		Deque<Integer> deque = new ArrayDeque<Integer>();
		
		deque.offer(10);
		deque.offer(20);
		deque.offer(30);
		System.out.println(deque);
		
		deque.offerFirst(40);
		deque.offerFirst(50);
		System.out.println(deque);
		
		deque.offerLast(60);
		deque.offerLast(70);
		System.out.println(deque);
		
		Deque<Integer> deque2 = new LinkedList<Integer>();
		
		deque2.offer(100);
		deque2.offer(200);
		deque2.offer(300);
		System.out.println(deque2);
		
		deque2.offerFirst(400);
		deque2.offerFirst(500);
		System.out.println(deque2);
		
		deque2.offerLast(600);
		deque2.offerLast(700);
		System.out.println(deque2);
	}
}
