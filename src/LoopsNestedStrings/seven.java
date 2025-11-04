package LoopsNestedStrings;

import java.util.Scanner;

public class seven {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum = 0;
        int number;

        do {
            System.out.print("Enter a number: ");
            number = input.nextInt();
            sum += number;
        } while (number != 0);
        System.out.println("Sum of numbers is: " + sum);

    }
}
