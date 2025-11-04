package LoopsNestedStrings;

import java.util.Scanner;

public class eighteen2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int num = input.nextInt();
        int reverse = 0;

        while (num > 0) {
            reverse = (reverse*10)+ num % 10;
            num /= 10;
        }
        System.out.println("Reverse number is: " + reverse);
    }
}
