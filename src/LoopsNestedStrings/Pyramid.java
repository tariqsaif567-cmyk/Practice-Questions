package LoopsNestedStrings;

import java.util.Scanner;

public class Pyramid {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        for (int i = 1; i <= number; i++) {
            for (int j = number; j >= i; j--) {
                System.out.print(" ");
            }
            for (int l = 1; l <= i; l++) {
                System.out.print(l);
            }
            for (int k = i-1; k >= 1; k--) {
                System.out.print(k);
            }

            System.out.println();
        }

    }
}
