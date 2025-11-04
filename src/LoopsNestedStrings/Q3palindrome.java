package LoopsNestedStrings;

import java.util.Scanner;

public class Q3palindrome {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = input.next();
        int lastIndex = word.length() - 1;
        boolean palindrome = true;

        for (int i = 0; i < word.length() / 2; i++) {
            if (word.charAt(i) != (word.charAt(lastIndex - i))) {
                palindrome = false;
                break;
            }
        }
        if (palindrome) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }

    }
}
