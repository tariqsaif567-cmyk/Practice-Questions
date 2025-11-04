package TheoryMid;

import java.util.Scanner;

public class Box {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the box size: ");
        int size = input.nextInt();
        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= size; j++) {
                if (i == 1 || j == 1 || i == j || i + j == size + 1 || i == size || j == size) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
