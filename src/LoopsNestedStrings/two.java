package LoopsNestedStrings;

import java.util.Scanner;

public class two {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int num = input.nextInt();
        if (num > 0)
            System.out.println("Positive number");
        else if (num < 0)
            System.out.println("Negative number");
        else 
            System.out.println("Zero");
        
    }
}
