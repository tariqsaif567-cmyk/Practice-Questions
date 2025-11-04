package LoopsNestedStrings;

import java.util.Scanner;

public class sixteen {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your marks: ");
        int marks = input.nextInt();
        if (marks >= 0 && marks <= 100) {
            if (marks >= 90) {
                System.out.println("The grade is A+");
            } else if (marks > 80 && marks < 90) {
                System.out.println("The grade is A");
            } else if (marks < 80 && marks >= 70) {
                System.out.println("The grade is B");
            } else if (marks < 70 && marks >= 60) {
                System.out.println("The grade is C");
            } else if (marks < 60 && marks >= 50) {
                System.out.println("The grade is D");
            } else {
                System.out.println("Fail");
            }
        } else {
            System.out.println("Invalid value of marks.");
        }
    }

}
