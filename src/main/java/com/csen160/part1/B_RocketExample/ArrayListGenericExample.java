package com.csen160.part1.B_RocketExample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class ArrayListGenericExample {
	public static void main(String[] args) {
		List<Integer> myIntArray=new ArrayList<Integer>();
		
		for (int i=1000000000;i>=0;i--) {
			myIntArray.add(i);
		}
		
		Collections.sort(myIntArray);
		
		List<Double> myDoubleArray=new ArrayList<Double>();
		
		for (int i=1000000000;i>=0;i--) {
			myDoubleArray.add((double) (100000000000000L+i));
		}
		Collections.sort(myIntArray);
		
		List<String> myStrArray=new ArrayList<>();
		
		for (int i=1000000000;i>=0;i--) {
			myStrArray.add(""+i);
		}
		Collections.sort(myIntArray);
	}
}