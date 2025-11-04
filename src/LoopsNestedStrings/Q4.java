package LoopsNestedStrings;

import java.util.Random;
import java.util.Scanner;

public class Q4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        System.out.print("Enter a N integer: ");
        int number = input.nextInt();

        for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= number; j++) {
                int rValue = (int) Math.pow(random.nextInt(number) + 1, 2);
                System.out.printf("%-3d", rValue);
            }
            System.out.println();
        }
    }
}
