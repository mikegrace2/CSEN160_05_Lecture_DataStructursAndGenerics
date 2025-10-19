package com.csen160.part1.H_ComparisonDemo3;

import java.util.Arrays;

public class ComparisonDemo3 { 
	public static void main(String args[]) { 
		PostalStamp [] stamps = new PostalStamp[5];
		
		// fill it
		stamps[0] = new PostalStamp(50,"US");
		stamps[1] = new PostalStamp(25,"US");
		stamps[2] = new PostalStamp(10,"US");
		stamps[3] = new PostalStamp(20,"UK");
		stamps[4] = new PostalStamp(5,"UK");
		
		// Sort by value
		System.out.println("Sorting by Stamp Value");
		Arrays.sort(stamps);
		
		for (int i = 0; i < stamps.length; ++i){
			System.out.println(stamps[i]);
		}
		
		System.out.println("Sorting by Stamp Country");
		// Sort by country
		Arrays.sort(stamps,new PostalStampComparator());
		
		for (int i = 0; i < stamps.length; ++i){
			System.out.println(stamps[i]);
		}	
	}
}