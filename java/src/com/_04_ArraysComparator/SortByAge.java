package com._04_ArraysComparator;

import java.util.Comparator;

public class SortByAge implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		Emp e1 = (Emp)o1;
		Emp e2 = (Emp)o2;
		return e1.age - e2.age;
	}
}
class SortById implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		Emp e1 = (Emp)o1;
		Emp e2 = (Emp)o2;
		return e1.id - e2.id;
	}
}
class SortByNName implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		Emp e1 = (Emp)o1;
		Emp e2 = (Emp)o2;
		return e1.name.compareTo(e2.name);
	}
}
