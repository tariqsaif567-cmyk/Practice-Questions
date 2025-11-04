package LoopsNestedStrings;

import java.util.Scanner;

public class thirteen {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String str = input.nextLine();
        int upperCase = 0;
        int lowerCase = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') {
                upperCase++;
            } else if (str.charAt(i) >= 'a' && str.charAt(i) <= 'z') {
                lowerCase++;
            }
        }
        System.out.println("Uppercase letters: " + upperCase);
        System.out.println("Lowercase letters: " + lowerCase);
    }
}
