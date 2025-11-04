package LoopsNestedStrings;

import java.util.Scanner;

public class Q8star {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        for (int i = 1; i <= number; i++) {
            for (int j = number; j >= i; j--) {
                System.out.print("  ");
            }
            for (int h = 1; h <= i; h++) {
                System.out.print("* ");
            }
            for (int k = 2; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i = number - 1; i >= 1; i--) {
            for (int j = number; j >= i; j--) {
                System.out.print("  ");
            }
            for (int h = i; h >= 1; h--) {
                System.out.print("* ");
            }
            for (int k = 2; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();

        }

    }
}
