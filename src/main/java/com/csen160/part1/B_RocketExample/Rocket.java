package com.csen160.part1.B_RocketExample;


public class Rocket {
	public Object value;
	
	public Rocket() {}
	
	public Rocket(Object value) {
		this.value=value;
	}

	public Object getValue() {
		return value;
	}

	public void setValue(Object value) {
		this.value = value;
	}
	
	public boolean isEmpty() {
		return value == null;
	}
	
	public void empty() {
		this.value=null;
	}
}
