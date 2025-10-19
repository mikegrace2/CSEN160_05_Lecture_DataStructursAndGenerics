package com.csen160.part2.J_MapSet;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;

public class MyMapExamples {
	public static Random r = new Random(System.currentTimeMillis());
	public static int low = 10;
	public static int high = 100;

	public static void main(String[] args) {
		//MyMapExamples.myHashMapExample();
		//MyMapExamples.myTreeMapExample();
		MyMapExamples.myLinkedHashMapExample();
	}
	
	public static void myHashMapExample() {
		Map<Integer, String> myMap=new HashMap<>();
		
		// Fill with i and random numbers from 0 to 99
		for (int i=0;i<10;i++) {
			Integer myInt = Integer.valueOf(r.nextInt(high-low) + low);
			String myString="Random<"+i+">";
			myMap.put(myInt, myString);
			System.out.println("Put: <"+myInt+", \""+myString+"\">");
		}
		
		Set<Integer> myIntSet=myMap.keySet();
		
		System.out.println("\nOutput keys: ");
		for (Integer myInt : myIntSet) {
			System.out.println("Key: "+myInt);	
		}
		
		System.out.println("\nDoes the map contains keys from 0 to 10?");
		for (int i=0;i<=10;i++) {
			if (myMap.containsKey(i))
				System.out.println("contains  "+i+"? "+myMap.containsKey(i));
			else
				System.out.println("Not cont. "+i+"? "+myMap.containsKey(i));
		}
		
		System.out.println("\nDoes the map contains values from 0 to 10?");
		for (int i=0;i<=10;i++) {
			String myString="Random<"+i+">";			
			if (myMap.containsValue(myString))
				System.out.println("contains "+i+"? "+myMap.containsValue(myString));
		}
	}
	
	public static void myTreeMapExample() {
		Map<Integer, String> myMap=new TreeMap<>();
		
		// Fill with i and random numbers from 0 to 99
		for (int i=0;i<10;i++) {
			Integer myInt = Integer.valueOf(r.nextInt(high-low) + low);
			String myString="Random<"+i+">";
			myMap.put(myInt, myString);
			System.out.println("Put: <"+myInt+", \""+myString+"\">");
		}
		
		Set<Integer> myIntSet=myMap.keySet();
		
		System.out.println("\nOutput keys: ");
		for (Integer myInt : myIntSet) {
			System.out.println("Key: "+myInt);	
		}
		
		System.out.println("\nDoes the map contains keys from 0 to 10?");
		for (int i=0;i<=10;i++) {
			if (myMap.containsKey(i))
				System.out.println("contains  "+i+"? "+myMap.containsKey(i));
			else
				System.out.println("NOT cont. "+i+"? "+myMap.containsKey(i));
		}
		
		System.out.println("\nDoes the map contains values from 0 to 10?");
		for (int i=0;i<=10;i++) {
			String myString="Random<"+i+">";			
			if (myMap.containsValue(myString))
				System.out.println("contains "+i+"? "+myMap.containsValue(myString));
		}	
	}
	
	public static void myLinkedHashMapExample() {
		Map<Integer, String> myMap=new LinkedHashMap<>();
		
		// Fill with i and random numbers from 0 to 99
		for (int i=0;i<10;i++) {
			Integer myInt = Integer.valueOf(r.nextInt(high-low) + low);
			String myString="Random<"+i+">";
			myMap.put(myInt, myString);
			System.out.println("Put: <"+myInt+", \""+myString+"\">");
		}
		
		Set<Integer> myIntSet=myMap.keySet();
		
		System.out.println("\nOutput keys: ");
		for (Integer myInt : myIntSet) {
			System.out.println("Key: "+myInt);	
		}
		
		System.out.println("\nDoes the map contains keys from 0 to 10?");
		for (int i=0;i<=10;i++) {
			if (myMap.containsKey(i))
				System.out.println("contains  "+i+"? "+myMap.containsKey(i));
			else
				System.out.println("NOT cont. "+i+"? "+myMap.containsKey(i));
		}
		
		System.out.println("\nDoes the map contains values from 0 to 10?");
		for (int i=0;i<=10;i++) {
			String myString="Random<"+i+">";			
			if (myMap.containsValue(myString))
				System.out.println("contains "+i+"? "+myMap.containsValue(myString));
		}	
	}	
}