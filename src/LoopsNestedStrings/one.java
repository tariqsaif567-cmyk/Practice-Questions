package LoopsNestedStrings;

import java.util.Scanner;

public class one {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        System.out.print("Enter your CGPA: ");
        double CGPA = input.nextDouble();

        System.out.println("Name: " + name + " | Age: " + age + " | CGPA: " + CGPA);

    }
}
