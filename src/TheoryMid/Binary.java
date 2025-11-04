package TheoryMid;

import java.util.Scanner;

public class Binary {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String binary = "";
        System.out.print("Enter an integer: ");
        int realNum = input.nextInt();
        int num = realNum;

        if (num == 0) {
            binary = "0";
        } else if (num == 1) {
            binary = "1";
        } else if (num >= 2) {
            while (num > 0) {
                binary = (num % 2) + binary;
                num /= 2;
            }
        }
        System.out.println("The binary number is: " + binary);
    }
}
