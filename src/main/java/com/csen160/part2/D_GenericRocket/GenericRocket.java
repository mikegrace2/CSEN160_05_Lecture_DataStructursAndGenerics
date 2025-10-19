package com.csen160.part2.D_GenericRocket;


public class GenericRocket<T> {
	public T value;
	
	public GenericRocket() {}
	
	public GenericRocket(T value) {
		this.value=value;
	}

	public T get() {
		return value;
	}

	public void set(T value) {
		this.value = value;
	}
	
	public boolean isEmpty() {
		return value == null;
	}
	
	public void empty() {
		this.value=null;
	}
}
