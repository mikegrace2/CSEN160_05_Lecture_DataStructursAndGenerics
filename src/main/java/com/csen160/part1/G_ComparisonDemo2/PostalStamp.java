// Parametrized Comparable interface
package com.csen160.part1.G_ComparisonDemo2;

class PostalStamp implements Comparable<PostalStamp>{
	private int value;
	private String country;
	
	public PostalStamp(int value, String country){
		this.value = value;
		this.country = country;
	}
	
	public int compareTo(PostalStamp second){
		if (value < second.value) 
			return -1;
		else if (value == second.value) 
			return 0;
		else	
			return 1;			
	}	
}
