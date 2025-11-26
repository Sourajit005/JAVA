//Bubble Sort - simple sorting algorithm that repeatedly compares adjacent elements in an array and swaps them if they are in the wrong order.


/*
 
 
 */
package com._02_Arrays;

import java.util.Arrays;

public class Array20_BubbleSort {
	public static void main(String[] args) {
		int [] a = {9, 8, 3, 10, 5};
		sort(a);
		System.out.println(Arrays.toString(a));
	}
	public static void sort(int[] a) {
		for(int i=0; i<a.length; i++) {
			for(int j=0; j<a.length-1;j++) {
				if(a[j]>a[j+1]) {
					int temp = a[j];
					a[j] = a[j+1];
					a[j+1] = temp;
				}
			}
		}
	}
}

/*
//WAJP to perform Bubble Sort on an array 


package com.Arrays;

public class Array20_BubbleSort {
    public static void main(String[] args) {
        int[] a = {5, 1, 4, 2, 8};
        int n = a.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;  // optimization

            for (int j = 0; j < n - i - 1; j++) {
                if (a[j] > a[j + 1]) {
                    // swap a[j] and a[j + 1]
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    swapped = true;
                }
            }

            // if no two elements were swapped in inner loop, array is sorted
            if (!swapped)
                break;
        }

        System.out.print("Sorted array: ");
        for (int num : a) {
            System.out.print(num + " ");
        }
    }
}
*/