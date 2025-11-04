package LoopsNestedStrings;

import java.util.Scanner;

public class seventeen {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int num = input.nextInt();
        int factors = 0;
        if (num > 0) {
            switch (num) {
                case 1:
                    System.out.println("Not Prime");
                    break;
                case 2:
                    System.out.println("Prime");
                    break;
                default:
                    for (int i = 2; i <= num / 2; i++) {
                        if (num % i == 0) {
                            factors++;
                            break;
                        }
                    }
            }
        }
        if (factors == 0) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }
    }
}
