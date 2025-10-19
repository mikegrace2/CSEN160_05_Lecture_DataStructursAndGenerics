package com.csen160.part1.E_AbstractList;

import java.util.AbstractList;

public class MyAbstractListImplementation<T> extends AbstractList<T>{
	private final T[] array;

	MyAbstractListImplementation(T[] array) {
		this.array = array;
    }

    @Override
    public T get(int index) {
        return this.array[index];
    }

    @Override
    public T set(int index, T element) {
        T oldValue = this.array[index];
        this.array[index] = element;
        return oldValue;
    }

    @Override
    public int size() {
        return this.array.length;
    }

    @Override
    public Object[] toArray() {
        return (Object[]) this.array.clone();
    }
}
