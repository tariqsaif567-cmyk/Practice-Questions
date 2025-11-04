package LoopsNestedStrings;

import java.util.Scanner;

public class Q6reverse {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = input.nextLine();
        int length = str.length();
        String reverse = "";
        for (int i = length - 1; i >= 0; i--) {
            reverse += str.charAt(i);
        }
        System.out.println("The reverse string is: " + reverse);
    }
}
