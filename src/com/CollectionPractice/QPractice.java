package com.CollectionPractice;

import java.util.PriorityQueue;
public class QPractice{
 public static void main(String[] args) {
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		pq.add(10);
		pq.offer(5);
		pq.add(4);                               //addition- offer,add
		pq.offer(2);
                                                //retrival-pee
		System.out.println(pq);                 //removal-poll,remove
		System.out.println(pq.peek());
	   System.out.println(pq.poll());
	   System.out.println(pq.poll());
		System.out.println(pq.remove(pq));
	 System.out.println(pq.contains(5));    
		System.out.println(pq);
	
 }
 
	

}   




