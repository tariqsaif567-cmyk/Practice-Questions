package LoopsNestedStrings;

import java.util.Scanner;

public class four {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();

        if (num1 >= num2 && num1 >= num3) {
            System.out.println("The largest number is first : " + num1);
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println("The largest number is second : " + num2);
        } else {
            System.out.println("The largest number is third : " + num3);
        }

    }
}
