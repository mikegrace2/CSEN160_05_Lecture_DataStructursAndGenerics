package com.csen160.part1._ListMapSet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class MyListIteratorExamples {
	public static void main(String[] args) {
		//MyListIteratorExamples.myCollectionsIterator();
		MyListIteratorExamples.myCollectionsListIterator();
	}

	public static void myCollectionsIterator() {
		// Vector Vector Vector Vector Vector Vector Vector Vector
		/*Collection<Integer> myVector=new Vector<Integer>();
		for (int i=0;i<10;i++)
			myVector.add(i);		
				
		Iterator<Integer> myItVec=myVector.iterator();
		while(myItVec.hasNext()) {
			Integer myInteger = myItVec.next();
			if (myInteger==5)
				myItVec.remove();
			
			System.out.println("myVector:"+myInteger);
		}*/

		// ArrayList ArrayList ArrayList ArrayList ArrayList ArrayList
		Collection<Integer> myArrayList=new ArrayList<Integer>();
		for (int i=0;i<10;i++)
			myArrayList.add(i);
		
		Iterator<Integer> myItArr=myArrayList.iterator();
		while(myItArr.hasNext()) {
			Integer myInteger = myItArr.next();			
			if (myInteger==5) {
				myItArr.remove();
				continue;
			}
			
			System.out.println("myArrayList:"+myInteger);
		}
		
		// LinkedList LinkedList LinkedList LinkedList LinkedList LinkedList 
		/*Collection<Integer> myLinkedList=new LinkedList<Integer>();
		for (int i=0;i<10;i++)
			myLinkedList.add(i);
				
		Iterator<Integer> myItLin=myLinkedList.iterator();
		while(myItLin.hasNext()) {
			Integer myInteger = myItLin.next();
			if (myInteger==5)
				myItVec.remove();
			
			System.out.println("myLinkedList:"+myInteger);	
		}	*/	
	}
	
	public static void myCollectionsListIterator() {
		// Vector Vector Vector Vector Vector Vector Vector Vector
		/*List<Integer> myVector=new Vector<Integer>();
		for (int i=0;i<10;i++)
			myVector.add(i);		
				
		ListIterator<Integer> myItVec=myVector.listIterator();
		while(myItVec.hasNext()) {
			Integer myInteger = myItVec.next();
			if (myInteger==5)
				myItVec.remove();
			
			System.out.println("myVector:"+myInteger);
		}*/

		// ArrayList ArrayList ArrayList ArrayList ArrayList ArrayList
		List<Integer> myArrayList=new ArrayList<Integer>();
		for (int i=0;i<10;i++)
			myArrayList.add(i);
		
		ListIterator<Integer> myItArr=myArrayList.listIterator();
		while(myItArr.hasNext()) {
			Integer myInteger = myItArr.next();			
			if (myInteger==3) {
				myItArr.remove();
				continue;
			}else if (myInteger==6) {
				myItArr.add(Integer.valueOf(100));
				myItArr.add(Integer.valueOf(10000));
				
				continue;
			}else {
				myItArr.set(Integer.valueOf(911));
			}
			
			System.out.println("size("+myArrayList.size()+") myArrayList:"+myInteger);
		}
		
		System.out.println();
		myItArr=myArrayList.listIterator();// get a new one
		while(myItArr.hasNext()) {
			Integer myInteger = myItArr.next();
			System.out.println("size("+myArrayList.size()+") myArrayList:"+myInteger);
		}			
		
		// LinkedList LinkedList LinkedList LinkedList LinkedList LinkedList 
		/*List<Integer> myLinkedList=new LinkedList<Integer>();
		for (int i=0;i<10;i++)
			myLinkedList.add(i);
				
		ListIterator<Integer> myItLin=myLinkedList.listIterator();
		while(myItLin.hasNext()) {
			Integer myInteger = myItLin.next();
			if (myInteger==5)
				myItLin.remove();
			
			System.out.println("myLinkedList:"+myInteger);	
		}*/		
	}
}
