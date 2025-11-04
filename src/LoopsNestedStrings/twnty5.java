package LoopsNestedStrings;

import java.util.Scanner;

public class twnty5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an armstrong number: ");
        int num = input.nextInt();
        int numcopy = num;
        String number = "" + num;
        int sum = 0;
        if (num > 0) {
            for (int i = 1; i <= number.length(); i++) {
                sum += Math.pow(num % 10, number.length());
                num /= 10;
            }
            if (numcopy == sum) {
                System.out.println("The number is an armstrong number");
            } else {
                System.out.println("The number is not an armstrong number");
            }

        } else {
            System.out.println("Incorrect value");
        }
    }
}
