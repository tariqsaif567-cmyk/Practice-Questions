package LoopsNestedStrings;

import java.util.Scanner;

public class twnty3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the term in fibonacci sequence: ");
        int num = input.nextInt();
        int fibonacci = 0;
        int first = 0;
        int second = 1;
        if (num > 0) {
            for (int i = 3; i <= num; i++) {

                switch (num) {
                    case 1:
                        break;
                    case 2:
                        fibonacci = 1;
                        break;
                    default:
                        fibonacci = first + second;
                        first = second;
                        second = fibonacci;
                }
            }
            System.out.println("The fibonnaci value for term " + num + " is: " + fibonacci);

        } else {
            System.out.println("Incorrect term given.");
        }
    }
}
