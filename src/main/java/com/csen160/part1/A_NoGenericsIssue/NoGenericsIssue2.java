

package com.csen160.part1.A_NoGenericsIssue;


public class NoGenericsIssue2 {
	public static void main(String[] args) {
		Object o = Integer.valueOf(42);
		String s = (String)o;
		System.out.println("String s="+s);
		
		long lo=15125;
		Long loe=new Long(576657);
	}
}