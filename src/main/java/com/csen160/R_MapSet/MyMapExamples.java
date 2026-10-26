package com.csen160.R_MapSet;

import java.util.HashMap;
import java.io.IOException;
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
		MyMapExamples.myThrowThrowsExample();
	}

	// `throws` declares that this method may pass an IOException to its caller.
	public static void checkMapKey(Map<Integer, String> map, Integer key) throws IOException {
		if (!map.containsKey(key)) {
			// `throw` creates and raises the exception.
			throw new IOException("Map does not contain key: " + key);
		}
		System.out.println("Found key " + key + ": " + map.get(key));
	}

	public static void myThrowThrowsExample() {
		Map<Integer, String> exampleMap = new HashMap<>();
		exampleMap.put(1, "one");

		try {
			checkMapKey(exampleMap, 1);  // succeeds
			checkMapKey(exampleMap, 2);  // throws IOException
		} catch (IOException e) {
			System.out.println("Caught exception: " + e.getMessage());
		}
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
