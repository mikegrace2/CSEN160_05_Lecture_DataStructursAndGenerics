package com.csen160.C_MapTest;


class Employee {
	private String name;
	private double salary;
	
	public Employee(String name) {
		this.name = name;
		this.salary = 0;
	}

    @Override
	public String toString() {
		return "[name=" + name + ", salary=" + salary + "]\n";
	}
}