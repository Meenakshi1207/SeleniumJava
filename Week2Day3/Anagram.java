package Week2Day3;

import java.util.Arrays;
import java.util.Iterator;

public class Anagram {
	public static void main(String[] args) {
		// Step 1: Define two input strings
        String text1 = "stops";
        String text2 = "potss";

        // Step 2: Check if lengths are equal
        if (text1.length() != text2.length()) {
            System.out.println("Lengths mismatch, therefore the strings are not an Anagram.");
            return; // Exit the program
        }

        // Step 3: Convert both strings to character arrays
        char[] chars1 = text1.toCharArray();
        char[] chars2 = text2.toCharArray();

        // Step 4: Sort both character arrays
        Arrays.sort(chars1);
        Arrays.sort(chars2);

        // Step 5: Check if sorted arrays are equal
        if (Arrays.equals(chars1, chars2)) {
            System.out.println("The given strings are Anagram.");
        } else {
            System.out.println("The given strings are not an Anagram.");
        }
    }
}