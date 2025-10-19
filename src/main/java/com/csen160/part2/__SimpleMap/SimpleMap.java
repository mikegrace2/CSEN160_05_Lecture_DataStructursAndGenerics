package com.csen160.part2.__SimpleMap;
import java.util.HashMap;
import java.util.Map;

public class SimpleMap {	
	public static void main(String[] args) {
		Map<String, Integer> grades = new HashMap<String, Integer>();
	
		grades.put("John", new Integer(67));
		grades.put("Jane", new Integer(88));
		grades.put("Fred", new Integer(72));
	
		Integer john = grades.get("John");
		System.out.println("John="+john);
		
		int sum=0;
		for (int number : grades.values()) {
			sum = sum + number;
		}
		System.out.println("sum="+sum);
	}
}