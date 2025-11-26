package com._01_Strings;

public class String35_MaximumOccurenceOfWordsInAString {
    public static void main(String[] args) {
        String str = "java is easy is very very in java is easy";

        String[] words = str.split(" ");

        boolean[] visited = new boolean[words.length];

        System.out.println("Word frequencies:\n");

        for (int i = 0; i < words.length; i++) {
            if (visited[i]) continue;
            
            int count = 1;
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    count++;
                    visited[j] = true;
                }
            }

            // Step 5: Print the word and its count
            System.out.println(words[i] + " = " + count);
        }
    }
}
