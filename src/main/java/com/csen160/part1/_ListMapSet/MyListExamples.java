package com.csen160.part1._ListMapSet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class MyListExamples {
	public static void main(String[] args) {
		MyListExamples.myArrayLists();
		MyListExamples.myCollectionArrayLists();
	}
	
	public static void myArrayLists() {
		// List List List List List List List List List List List List
		List<Integer> myVector=new Vector<Integer>();
		for (int i=0;i<10;i++)
			myVector.add(i);
		
		List<Integer> myArrayList=new ArrayList<Integer>();
		for (int i=0;i<10;i++)
			myArrayList.add(i);
		
		List<Integer> myLinkedList=new LinkedList<Integer>();
		for (int i=0;i<10;i++)
			myLinkedList.add(i);
		
		// Output
		for (int i=0;i<10;i++) {
			System.out.println("myVector:"+myVector.get(i));
			System.out.println("myArrayList:"+myArrayList.get(i));
			System.out.println("myLinkedList:"+myLinkedList.get(i));
		}
	}

	public static void myCollectionArrayLists() {
		// List List List List List List List List List List List List
		Collection<Integer> myVector=new Vector<Integer>();
		for (int i=0;i<10;i++)
			myVector.add(i);
		
		Collection<Integer> myArrayList=new ArrayList<Integer>();
		for (int i=0;i<10;i++)
			myArrayList.add(i);
		
		Collection<Integer> myLinkedList=new LinkedList<Integer>();
		for (int i=0;i<10;i++)
			myLinkedList.add(i);
		
		// Output
		for (Integer myInteger : myVector)
			System.out.println("myVector:"+myInteger);
		for (Integer myInteger : myArrayList)
			System.out.println("myArrayList:"+myInteger);		
		for (Integer myInteger : myLinkedList)
			System.out.println("myLinkedList:"+myInteger);			
	}
}
