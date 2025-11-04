package LoopsNestedStrings;

import java.util.Scanner;

public class twntyone {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();

        for (int i = 10; i >= 1; i--) {
            System.out.println(num + " * " + i + " = " + (num * i));
        }
    }
}
