package com.csen160.part1.F_ComparisonDemo1;

import java.util.Arrays;

public class ComparisonDemo1 {
	public static void main(String args[]) { 
		PostalStamp one = new PostalStamp(35,"US");
		PostalStamp two = new PostalStamp(35,"US");
		
		System.out.println(one.compareTo(two));
		
		PostalStamp [] stamps = new PostalStamp[5];
		
		// fill it
		stamps[0] = new PostalStamp(50,"US");
		stamps[1] = new PostalStamp(25,"US");
		stamps[2] = new PostalStamp(10,"US");
		stamps[3] = new PostalStamp(20,"UK");
		stamps[4] = new PostalStamp(5,"UK");
		
		Arrays.sort(stamps);
		
		for (int i = 0; i < stamps.length; ++i){
			System.out.println(stamps[i]);
		}
	}
}