package LoopsNestedStrings;

import java.util.Scanner;

public class Q5pattern {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a N integer: ");
        int number = input.nextInt();

        for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
