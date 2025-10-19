package com.csen160.part1.H_ComparisonDemo3;

// a Comparator
class PostalStamp implements Comparable<PostalStamp>{
	protected int value;
	protected String country;
	
	public PostalStamp(int value, String country){
		this.value = value;
		this.country = country;
	}
	
	public int getValue() { 
		return this.value;
	}
	
	public String getCountry() { 
		return this.country;
	}
	
	public int compareTo(PostalStamp second){
		if (value < second.value) 
			return -1;
		else if (value == second.value) 
			return 0;
		else	
			return 1;			
	}
	
	public String toString(){
		return value+" "+country ;
	}		
}
