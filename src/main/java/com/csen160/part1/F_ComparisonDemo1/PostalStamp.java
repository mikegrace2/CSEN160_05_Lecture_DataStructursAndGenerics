package com.csen160.part1.F_ComparisonDemo1;


public class PostalStamp  implements Comparable {
	private int value;
	private String country;
	
	public PostalStamp(int value, String country){
		this.value = value;
		this.country = country;
	}
	
	public int compareTo(Object second){
		PostalStamp other = (PostalStamp) second;
		
		if (value < other.value) 
			return -1;
		else if (value == other.value) 
			return 0;
		else	
			return 1;
	}
	
	public String toString(){
		return value+" "+country ;
	}
}
