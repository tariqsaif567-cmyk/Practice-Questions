package TheoryMid;

import java.util.Scanner;

public class WeirdShit {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a 4-digit number: ");
        int num = input.nextInt();
        int copy = num;
        int sum = 0;
        if (copy >= 1000 && copy <= 9999) {
            for (int i = 1; i <= 4; i++) {
                sum += copy % 10;
                copy /= 10;
            }
            if (sum % 2 == 0) {
                num *= 10;
            } else {
                num = num * 10 + 1;
            }
            System.out.println("Original Number = " + (num / 10));
            System.out.println("Output Number = " + num);
        } else {
            System.out.println("Incorrect input");
        }
    }
}
