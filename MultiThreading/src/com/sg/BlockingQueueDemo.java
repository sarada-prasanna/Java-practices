package com.sg;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueDemo {
	public static int QUEUE_CAPACITY = 10;
	public static BlockingQueue<Integer> taskQueue = new ArrayBlockingQueue<Integer>(QUEUE_CAPACITY);
	
	
	public static void main(String[] args) {
		Thread producerThread = new Thread(()->{
			try{
				for(int i=1;i<=20;i++) {
					taskQueue.put(i);
					System.out.println("Task produced : "+i);
					Thread.sleep(10);
				}
			}catch(Exception e){
				Thread.currentThread().interrupt();
			}
		});
		
		Thread consumerThread1 = new Thread(()->{
			try{
				while(true) {
					int task = taskQueue.take();
					processTask(task, "Consumer 1");
				}
			}catch(Exception e) {
				Thread.currentThread().interrupt();
			}
		});
		
		Thread consumerThread2 = new Thread(()->{
			try{
				while(true) {
					int task = taskQueue.take();
					processTask(task, "Consumer 1");
				}
			} catch (Exception e) {
				Thread.currentThread().interrupt();
			}
		});
		
		producerThread.start();
		consumerThread1.start();
		consumerThread2.start();
	}
	
	private static void processTask(int task,String consumerName) throws InterruptedException {
		System.out.println("Task being processed by "+ consumerName + " : "+task);
		Thread.sleep(1000);
		System.out.println("Task consumed by " + consumerName + " : "+task);
	}
}
