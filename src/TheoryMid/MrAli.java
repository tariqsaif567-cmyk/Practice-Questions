package TheoryMid;

import java.util.Scanner;

public class MrAli {

    public static void main(String[] args) {
        System.out.print("Enter the numbers(0 to stop): ");
        Scanner input = new Scanner(System.in);
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE, third = Integer.MIN_VALUE;
        while (true) {
            int num = input.nextInt();
            if (num == 0) {
                break;
            }

            if (num > first) {
                third = second;
                second = first;
                first = num;
            } else if (num > second) {
                third = second;
                second = num;
            } else if (num > third) {
                third = num;
            }

        }

        System.out.println("The three highest numbers: " + first + " > " + second + " >" + third);
    }
}
