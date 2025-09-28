package com.trials;

import com.algorithms.datastructures.Queue;

public class QueueMain {

	public static void main(String[] args) {
		Queue q = new Queue(5);
		
		q.dequeue();
		q.enqueue(25);
		q.traverse();
		
	}

}
