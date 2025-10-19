package com.csen160.part1.E_AbstractList;

public class Laucher {
	public static void main(String[] args) {
		String[] arr = {"one", "two", "three"};
		MyAbstractListImplementation<String> myList=new MyAbstractListImplementation<String>(arr);
	   
		myList.get(1);
		System.out.println("Size: "+myList.size());
	    System.out.println("MyList: "+myList);
	}
}
