package LoopsNestedStrings;

import java.util.Scanner;

public class eleven {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String str = input.nextLine();
        String given = str.toLowerCase();
        String palindrome = "";

        for (int i = given.length() - 1; i >= 0; i--) {
            palindrome += given.charAt(i);
        }
        if (given.equals(palindrome)) {
            System.out.println("Palindrome.");
        } else {
            System.out.println("Not Palindrome.");
        }

    }

}
