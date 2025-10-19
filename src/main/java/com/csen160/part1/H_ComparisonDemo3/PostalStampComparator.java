package com.csen160.part1.H_ComparisonDemo3;

import java.util.Comparator;

public class PostalStampComparator implements Comparator<PostalStamp>{
	public int compare (PostalStamp first, PostalStamp second){
		return first.getCountry().compareTo(second.getCountry());
	}
}
