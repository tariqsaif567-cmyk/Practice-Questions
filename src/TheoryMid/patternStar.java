package TheoryMid;

import java.util.Scanner;

public class patternStar {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an odd integer: ");
        int oddNum = input.nextInt();
        if (oddNum % 2 != 0) {
            for (int i = 1; i <= oddNum; i++) {
                for (int j = 1; j <= oddNum; j++) {
                    if (i == oddNum / 2 + 1 || j == oddNum / 2 + 1 || i == j || i + j == oddNum + 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
    }
}
