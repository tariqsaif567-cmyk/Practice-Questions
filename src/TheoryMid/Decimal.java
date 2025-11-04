package TheoryMid;

import java.util.Scanner;

public class Decimal {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = input.next();
        int length = binary.length();
        int decimal = 0;
        int flow = length - 1;
        for (int i = 0; i < length; i++) {
            decimal += (binary.charAt(flow)-'0') * Math.pow(2, i);
            flow--;
        }
        System.out.println("The decimal number is: " + decimal);

    }
}
