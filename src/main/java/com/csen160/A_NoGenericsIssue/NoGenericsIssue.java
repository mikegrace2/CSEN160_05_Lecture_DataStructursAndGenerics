package com.csen160.A_NoGenericsIssue;

public class NoGenericsIssue {
	public static void main(String[] args) {
		Object o = "HelloWorld";
		System.out.println("Object o="+o.toString());
		
		String s = (String)o;
		System.out.println("String s="+s.toString());
	}
}
