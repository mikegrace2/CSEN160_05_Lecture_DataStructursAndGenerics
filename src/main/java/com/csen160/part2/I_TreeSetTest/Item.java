package com.csen160.part2.I_TreeSetTest;

class Item implements Comparable<Item> {
	private String description;
	private int partNumber;
	
	public Item(String aDescription, int aPartNumber) {
		description = aDescription;
		partNumber = aPartNumber;
	}

	public String getDescription() {
		return description;
	}

	public String toString() {
		return "[descripion=" + description + ", partNumber=" + partNumber + "]\n";
	}

	public boolean equals(Object otherObject) {
		if (this == otherObject)
			return true;
		if (otherObject == null)
			return false;
		if (getClass() != otherObject.getClass())
			return false;
		
		Item other = (Item) otherObject;
		return description.equals(other.description) && partNumber == other.partNumber;
	}

	public int hashCode() {
		return 13 * description.hashCode() + 17 * partNumber;
	}

	public int compareTo(Item other) {
		return partNumber - other.partNumber;
	}
}
