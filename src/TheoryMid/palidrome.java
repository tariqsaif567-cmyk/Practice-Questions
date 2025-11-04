package TheoryMid;

import java.util.Scanner;

public class palidrome {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String str = input.next();
        int length = str.length() - 1;
        boolean condition = true;
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(length)) {
                condition = false;
                break;
            }
            length--;
        }
        if (condition) {
            System.out.println("The number is a palidrome");
        }else{
            System.out.println("Not palindrome");
        }
    }
}
