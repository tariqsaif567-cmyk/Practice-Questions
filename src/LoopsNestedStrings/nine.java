package LoopsNestedStrings;

import java.util.Scanner;

public class nine {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String str = input.nextLine();
        int vowels = 0;
        String given = str.toLowerCase();
        for (int i = 0; i < given.length(); i++) {
            char alphabet = given.charAt(i);
            if (alphabet == 'a' || alphabet == 'e' || alphabet == 'i' || alphabet == 'o' || alphabet == 'u') {
                vowels++;
            }
        }
        System.out.println("The number of vowels in the string are: " + vowels);
    }
}
