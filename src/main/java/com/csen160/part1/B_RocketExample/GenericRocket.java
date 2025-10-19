package com.csen160.part1.B_RocketExample;


public class GenericRocket<T> {
	public T value;
	
	public GenericRocket() {}

	public GenericRocket(T value) {
		this.value=value;
	}
	
	public T getValue() {
		return value;
	}

	public void setValue(T value) {
		this.value = value;
	}
	
	public boolean isEmpty() {
		return value == null;
	}
	
	public void empty() {
		this.value=null;
	}
}
