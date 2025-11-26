package com._01_Strings;



import java.util.Scanner;

//public class String03_ReverseWordInSentence {
//	public static void main(String[] args) {
//		String str = "java is ready";
//		String[] words = str.split(" ");
//		System.out.println("Reversed sentence: ");
//		for(int i = words.length - 1; i>=0;i--) {
//			System.out.print(words[i] + " ");
//		}
//	}
//}
//----------------------------------------------------------------------------------
//public class ReverseEachWordInASentence {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a sentence: ");
//        String s = sc.nextLine();
//
//        String[] words = s.split(" ");  // Split into words
//        String result = "";
//
//        for (String w : words) {        // For each word
//            String rev = "";
//            for (int i = w.length() - 1; i >= 0; i--) {
//                rev += w.charAt(i);     // Reverse the word
//            }
//            result += rev + " ";        // Add reversed word to result
//        }
//
//        System.out.println(result.trim());  // Print final output
//        sc.close();
//    }
//}
//-----------------------------------------------------------------------------
public class String03_ReverseWordInSentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String: ");
        String s = sc.nextLine();
        int i = s.length() - 1;
        int j = i;
        String res = "";
        while (i >= 0) {
            if (s.charAt(i) == ' ' || i == 0) {
                int k = (i == 0) ? i : i + 1;
                while (k <= j) {
                    res += s.charAt(k);
                    k++;
                }
                res += " ";
                j = i - 1;
            }
            i--;
        }
        System.out.println("Reversed Sentence: " + res.trim());
        sc.close();
    }
}

