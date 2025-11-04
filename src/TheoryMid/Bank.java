package TheoryMid;

import java.util.Scanner;

public class Bank {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int balance = 100000;

        System.out.println("ABC ATM System");
        System.out.print("Enter your PIN: ");
        int pin = input.nextInt();
        if (!pinVerification(pin)) {
            System.exit(0); // Stop execution if PIN is invalid
        }

        System.out.println("Welcome to the ATM System");
        System.out.println("Press 1: Check Balance");
        System.out.println("Press 2: Deposit Money");
        System.out.println("Press 0: Exit the System");
        System.out.print("Enter your choice: ");
        int choice = input.nextInt();
        while (true) {
            if (choice == 1) {
                checkBalance(balance);

            } else if (choice == 2) {

                balance = depositMoney(balance);
                System.out.println("The new balance is: " + balance);

            } else {
                System.out.println("Thank you for using the ATM System");
                break;
            }
            System.out.print("Do you want to perform another transaction: ");
            choice = input.nextInt();
        }
    }

    public static boolean pinVerification(int pin) {
        Scanner input = new Scanner(System.in);
        int setpin = 1234;

        for (int tries = 1; tries <= 3; tries++) {
            if (setpin == pin) {
                break;
            } else {
                System.out.println("Try again");
            }
            System.out.print("Enter your PIN: ");
            pin = input.nextInt();
            if (tries >= 3) {
                System.out.println("Card has been Blocked");

            }
        }

        return (setpin == pin);
    }

    public static void checkBalance(int balance) {
        System.out.println("Your balance is: " + balance);

    }

    public static int depositMoney(int balance) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter amount to Deposit: ");
        int deposit = input.nextInt();
        balance += deposit;

        return (balance);

    }
}
