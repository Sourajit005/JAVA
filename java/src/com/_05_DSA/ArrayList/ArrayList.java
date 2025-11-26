package com._05_DSA.ArrayList;

public class ArrayList {
	Object [] o = new Object[10];
	int count = 0;
	
	//add element in list. If array is full, calls increase().
	public void add(Object ele) {
		if(count >= o.length) increase();
		o[count++] = ele;
	}
	
	//Adds an element at a given index, shifting others to the right.
	public void addIndex(Object ele, int index) {
		if(count >= o.length) 
			increase();
		if(index < 0 || index > size())
			throw new ArrayIndexOutOfBoundsException();
		for(int i=size(); i>index; i--) {
			o[i] = o[i-1];
		}
		o[index] = ele;
		count++;
	}

	
	//Increases array size by 1.5× when it’s full.
	public void increase() {
		Object	[] a = new Object[o.length + o.length/2];
		for(int i=0; i<o.length; i++) {
			a[i] = o[i];
		}
		o = a;
	}
	
	//Returns the number of elements stored.
	public int size() {
		return count;
	}
	
	//Returns true if no elements exist.
	public boolean isEmpty() {
		return count==0;
	}
	
	//Returns the element at a specific index.
	public Object get(int index) {
		if(index < 0 || index > size())
				throw new ArrayIndexOutOfBoundsException();
		return o[index];
	}
	
	//Replaces the element at a specific index.
	public void set(Object ele, int index) {
		if(index < 0 || index > size()) {
			throw new ArrayIndexOutOfBoundsException();
		}
		o[index] = ele;
	}
	
	//Removes the element at the given index and shifts others left
	public void remove(int index) {
		if(index < 0 || index >= size()) 
			throw new ArrayIndexOutOfBoundsException();
		for(int i=index; i < size();i++) {
			o[i] = o[i+1];
		}
		o[size() - 1] = null;
		count--;
	}
		
	//show all elements in the list
	public void display() {
		for(int i = 0; i<size(); i++) {
			System.out.println(get(i));
		}
	}
	
	//Print if the elements is present in the arrayList
	public boolean contains(Object key) {
		for(int i=0; i<count; i++) {
			if(o[i].equals(key)) {
				return true;
			}
		}
		return false;
	}
}


