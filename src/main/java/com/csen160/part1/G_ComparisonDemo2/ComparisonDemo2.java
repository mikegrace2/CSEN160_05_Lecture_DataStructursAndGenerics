package com.csen160.part1.G_ComparisonDemo2;


public class ComparisonDemo2 { 
	public static void main(String args[]) { 
		PostalStamp one = new PostalStamp(35,"US");
		PostalStamp two = new PostalStamp(35,"US");
		
		System.out.println(one.compareTo(two));
	}
}