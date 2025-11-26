/* WAJP to remove the duplicate values in an array */
package com._02_Arrays;

public class Array19_RemoveDuplicateElements {
    public static void main(String[] args) {
        int[] a = {1, 2, 4, 5, 2, 4, 1};
        int n = a.length;
        int[] temp = new int[n];
        int newLength = 0;
        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;
            for (int j = 0; j < newLength; j++) {
                if (a[i] == temp[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                temp[newLength] = a[i];
                newLength++;
            }
        }
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < newLength; i++) {
            System.out.print(temp[i] + " ");
        }
    }
}

//USING HASH SET
/* WAJP to remove the duplicate values in an array */
//package com.Arrays;
//
//import java.util.*;
//
//public class Array19_RemoveDuplicateElements {
//    public static void main(String[] args) {
//        int[] a = {1, 2, 4, 5, 2, 4, 1};
//
//        Set<Integer> set = new LinkedHashSet<>(); // preserves order
//        for (int num : a) {
//            set.add(num);
//        }
//
//        System.out.println("Array after removing duplicates: " + set);
//    }
//}
