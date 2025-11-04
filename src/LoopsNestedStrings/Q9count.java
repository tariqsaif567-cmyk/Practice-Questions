package LoopsNestedStrings;

import java.util.Scanner;

public class Q9count {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a Sentence: ");
        String Sentence = input.nextLine();

        int vowelCount = 0;
        int consonantCount = 0;
        String lowerCase = Sentence.toLowerCase();

        for (int i = 0; i < Sentence.length(); i++) {
            char letter = lowerCase.charAt(i);

            if (letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u') {
                vowelCount++;
            } else if (letter >= 'b' && letter <= 'z') {
                consonantCount++;
            }

        }
        System.out.println("The number of vowels in the sentence are: " + vowelCount);
        System.out.println("The number of consonants in the sentence are: " + consonantCount);

    }

}
