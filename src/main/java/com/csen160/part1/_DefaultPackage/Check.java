package com.csen160.part1._DefaultPackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class Check {
	public static void main(String[] args) {
		Collection<Integer> myStringCol=new ArrayList<Integer>();
		List<Integer> myStringList=(List<Integer>) myStringCol;
		
		myStringCol.isEmpty(); // 27 func
		myStringList.isEmpty(); // 47 functions
		
		for (int i=0;i<5;i++) {
			myStringList.add(i);
		}
		
		Iterator<Integer> myIt=myStringList.iterator();
		
		// classic iterator loop
		while(myIt.hasNext()) {
			Integer inti=myIt.next();
			System.out.println("1. inti="+inti);			
		}		
		
		myIt=myStringList.iterator();
		
		// Iterator loop
		System.out.println();
		for (int i=0;myIt.hasNext();i++) {
			Integer inti=myIt.next();
			System.out.println("2. inti="+inti);
		}
		
		// for-each loop
		System.out.println();
		for (Integer it : myStringList) {
			System.out.println("3. It="+it);
		}
	}
}