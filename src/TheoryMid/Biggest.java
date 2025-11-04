package TheoryMid;

import java.util.Scanner;

public class Biggest {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int first = input.nextInt();
        System.out.print("Enter second number: ");
        int second = input.nextInt();
        System.out.print("Enter third number: ");
        int third = input.nextInt();
        
        System.out.println("The largest number is: " + (Math.max(first, Math.max(second, third))));
    }
}
