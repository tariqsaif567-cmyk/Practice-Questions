package LoopsNestedStrings;

import java.util.Scanner;

public class nineteen {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your String: ");
        String str = input.nextLine();
        String value = str.toLowerCase();
        int consonants = 0;
        for (int i = 0; i < value.length(); i++) {
            char letter = value.charAt(i);
            if (letter >= 'a' && letter <= 'z') {
                if (!(letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u')) {
                    consonants++;
                }
            }

        }
        System.out.println("The number of consonants in the string are: " + consonants);
    }
}
