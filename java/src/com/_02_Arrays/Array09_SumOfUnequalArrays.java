//WAJP to print sum of two unequal arrays without creating third array.

//int a[] = {1, 2, 3}
//int b[] = {1, 2, 3, 4, 5}

package com._02_Arrays;

public class Array09_SumOfUnequalArrays {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 5, 7, 8, 9};
        int b[] = {1, 2, 3, 4, 5};

        //find the minimum length
        int minLength = Math.min(a.length, b.length);
        //int minLength = a.length<b.length?a.length:b.length;
        
        //add upto minimum length
        for (int i = 0; i < minLength; i++) {
            System.out.print((a[i]+b[i]) + " ");
        }
        //find sum upto a
        for (int i = minLength; i<a.length; i++) {
            System.out.print(a[i] + " ");
        }
        //find sum upto b
        for (int i = minLength; i<b.length; i++) {
            System.out.print(b[i] + " ");
        }
        System.out.println();
    }
}
/*
import java.util.Arrays;

public class Array9_SumOfUnequalArrays{
	public static void main(String[] args) {
		int a[] = {1, 2, 3};
		int b[] = {1, 2, 3, 4, 6};
		int n = a.length < b.length ? a.length : b.length;
		for(int i=0; i<n ;i++) {
			if(a.length > b.length) {
				a[i] = a[i] + b[i];
			}else {
				b[i] = a[i] + b[i];
			}
		}
		b = a.length > b.length ? a : b;
		System.out.println(Arrays.toString(b));
	}
}
*/