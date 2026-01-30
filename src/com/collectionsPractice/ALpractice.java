package com.collectionsPractice;
import java.util.Arrays;
import java.util.ArrayList;
public class ALpractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer[] arr = new Integer[] {1,2,3,4,5};
       ArrayList<Integer> al1 = new ArrayList<>(Arrays.asList(arr));
       al1.add(5);
       al1.add(0,8);
       System.out.println(al1);
       
      System.out.println(al1.size());
      System.out.println(al1.get(2));
	}

}
