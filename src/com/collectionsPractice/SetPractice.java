package com.collectionsPractice;
import java.util.HashSet;
import java.util.Set;

public class SetPractice {

	public static void main(String[] args) {
		// HashSet-HashMap-Array of nodes(key,value)
     // Set <Integer> hs = new HashSet<>();
		HashSet <Integer> hs = new HashSet<>();
		hs.add(3);
		hs.add(50);
		hs.add(70);
		hs.add(15);
		//System.out.println(hs.remove(70));
		//hs.remove(70);
		//System.out.println(hs.contains(70));
    for(Integer element:hs)
    {
    	System.out.println(element);
    }
		System.out.println(hs);
    
	}

}
