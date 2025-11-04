package LoopsNestedStrings;

import java.util.Scanner;

public class twnty4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String str = input.nextLine();
        String value = str.toLowerCase();
        int alphabets = 0;
        int digits = 0;
        int special = 0;
        for (int i = 0; i < value.length(); i++) {
            char character = value.charAt(i);
            if (character >= 'a' && character <= 'z')
                alphabets++;
            else if (character >= '0' && character <= '9')
                digits++;
            else 
                special++;
            
        }
        System.out.println("Alphabets: " + alphabets);
        System.out.println("Digits: " + digits);
        System.out.println("Special charcters: " + special);
    }

}
