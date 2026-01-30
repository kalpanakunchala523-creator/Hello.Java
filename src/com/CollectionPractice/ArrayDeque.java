package com.CollectionPractice;

	import java.util.ArrayDeque;
	public class AClass {
	public static void Main(String[] args){
		ArrayDeque<String> ad = new ArrayDeque<>();
		ad.add("apple");
		ad.addFirst("orange");
		ad.addLast("banana");
		ad.offer("mango");
		ad.offerLast("grapes");
		System.out.println(ad);
System.out.println(ad.peek());
System.out.println(ad.peekFirst());
System.out.println(ad.peekLast());

}
	}
