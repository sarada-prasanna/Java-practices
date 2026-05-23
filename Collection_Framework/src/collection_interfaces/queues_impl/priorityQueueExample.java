package collection_interfaces.queues_impl;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class priorityQueueExample {
	public static void main(String[] args) {
		PriorityQueue<Integer> priorityQueue = new PriorityQueue<Integer>();
		
		priorityQueue.offer(10);
		priorityQueue.offer(20);
		priorityQueue.offer(30);
		System.out.println(priorityQueue);
		
		priorityQueue.add(40);
		System.out.println(priorityQueue);
		priorityQueue.clear();
		System.out.println(priorityQueue);
		
		List<StudentMarks> list = new ArrayList<StudentMarks>();
		list.add(new StudentMarks(30, 12));
		list.add(new StudentMarks(20, 85));
		list.add(new StudentMarks(60, 89));
		list.add(new StudentMarks(80, 43));
		list.add(new StudentMarks(90, 45));
		list.add(new StudentMarks(70, 46));

		
		PriorityQueue<StudentMarks> pq = new PriorityQueue<StudentMarks>(list);
		List<StudentMarks> top3 = new ArrayList<>();
		
		int index = 0;
		while(!pq.isEmpty()) {
			if(index == 3) 
				break;
			top3.add(pq.poll());
			index++;
		}
		System.out.println(top3);
		
		PriorityQueue<Integer> pq2 = new PriorityQueue<Integer>(new MyCustomComparator());
		pq2.offer(50);
		pq2.offer(3);
		pq2.offer(40);
		
		List<Integer> list2 = new ArrayList<Integer>();
		int index2 = 0;
		while(!pq2.isEmpty()) {
			if(index == 2) {
				break;
			}
			list2.add(pq2.poll());
			index++;
		}
		System.out.println(list2);
		System.out.println(pq2);
		
	}
}
