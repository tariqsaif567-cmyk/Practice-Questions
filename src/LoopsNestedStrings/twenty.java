package LoopsNestedStrings;

import java.util.Scanner;

public class twenty {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        int sum = 0;
        for (int i = 2; i <= num; i += 2) {
            sum += i;
        }
        System.out.println("The sum of even numbers from 1 to " + num + " is: " + sum);
    }

}
