package com.csen160.part2.I_TreeSetTest;

import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

public class TreeSetTest {
	public static void main(String[] args) {
		SortedSet<Item> parts = new TreeSet<Item>();
		parts.add(new Item("Toaster", 1234));
		parts.add(new Item("Widget", 4562));
		parts.add(new Item("Modem", 9912));

		System.out.println("Sort by part number:\n" + parts);
		System.out.println("======================================");

		SortedSet<Item> sortByDescription = new TreeSet<Item>(new Comparator<Item>() {
			public int compare(Item a, Item b) {
				String descrA = a.getDescription();
				String descrB = b.getDescription();
				return descrA.compareTo(descrB);
			}
		});

		sortByDescription.addAll(parts);
		System.out.println("Sort by Description:\n" + sortByDescription);
		System.out.println("======================================");
	}
}