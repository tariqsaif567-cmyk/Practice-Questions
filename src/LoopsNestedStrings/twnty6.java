package LoopsNestedStrings;

import java.util.Scanner;

public class twnty6 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String str = input.nextLine();
        str = str.trim();
        str = str.toLowerCase();
        int word = 1;
        for (int i = 0; i < str.length(); i++) {
            char letter = str.charAt(i);
            if (letter == ' ' && i + 1 < str.length() && str.charAt(i + 1) >= 'a' && str.charAt(i + 1) <= 'z') {
                word++;
            }
        }
        System.out.println("The number of words in String are: " + word);
    }

}
