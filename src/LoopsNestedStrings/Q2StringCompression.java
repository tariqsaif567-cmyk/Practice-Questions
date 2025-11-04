package LoopsNestedStrings;

import java.util.Scanner;

public class Q2StringCompression {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string to compress: ");
        String str = input.nextLine();
        
        if (str.isEmpty()) {
            System.out.println("Empty string");
            return;
        }
        
        String value = str.toLowerCase();
        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 0; i < value.length(); i++) {
            // If we're at the last character OR current char is different from next
            if (i == value.length() - 1 || value.charAt(i) != value.charAt(i + 1)) {
                compressed.append(value.charAt(i));
                compressed.append(count);
                count = 1; // Reset count for new character
            } else {
                count++; // Same character, increment count
            }
        }
        
        System.out.println("Compressed string: " + compressed.toString());
    }
}