package com.collectionsPractice;
import java.util.*;
//Vector
public class VPractice {
	public static void main(String args[]) {
		//size-no of elements presents in list
		//capacity-Array capacity
		Vector V1 = new Vector();
		V1.add("kalpana");
		V1.add("priya");
		V1.add(0, "mouni");
		
		Vector V2=new Vector();
		V2.add("latha");
	    V2.add("divya");
  	  System.out.println(V1);

	   for(int i=0;i<V2.size();i++) {
    	  V1.add(V2.get(i));
	   }
    	  System.out.println(V1);
    	  System.out.println(V1.lastindexOf("priya"));
      
	}
}
				
				
				
				
				
				
				
				
				
				
				
				
				
		
