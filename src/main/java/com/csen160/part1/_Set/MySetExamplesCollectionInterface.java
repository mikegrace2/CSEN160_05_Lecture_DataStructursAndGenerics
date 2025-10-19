package com.csen160.part1._Set;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class MySetExamplesCollectionInterface {
	public static void main(String[] args) {
		MySetExamplesCollectionInterface.myHashSetExample();
		MySetExamplesCollectionInterface.myTreeSetExample();
		MySetExamplesCollectionInterface.myLinkedHashSetExample();
	}
	
	public static void myHashSetExample() {
		// HashSet HashSet HashSet HashSet HashSet HashSet HashSet
		Collection<Integer> myHashSet=new HashSet<>();
		
		for (int i=10;i>=0;i--)
			myHashSet.add(i);
		
		for (Integer myInt : myHashSet)
			System.out.println("myHashSet: "+myInt);		
	}
	
	public static void myTreeSetExample() {		
		// TreeSet TreeSet TreeSet TreeSet TreeSet TreeSet TreeSet
		Collection<Integer> myTreeSet=new TreeSet<>();

		for (int i=10;i>=0;i--)
			myTreeSet.add(i);
		
		for (Integer myInt : myTreeSet)
			System.out.println("myTreeSet: "+myInt);
	}
	
	public static void myLinkedHashSetExample() {		
		// LinkedHashSet LinkedHashSet LinkedHashSet LinkedHashSet
		Collection<Integer> myLinkedHashSet=new LinkedHashSet<>();

		for (int i=10;i>=0;i--)
			myLinkedHashSet.add(i);
		
		for (Integer myInt : myLinkedHashSet)
			System.out.println("myLinkedHashSet: "+myInt);
	}	
}