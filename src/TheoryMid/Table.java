package TheoryMid;

import java.util.Scanner;

public class Table {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the year: ");
        int year = input.nextInt();
        System.out.print("Enter the day: ");
        int startDay = input.nextInt();
        int days;

        for (int month = 1; month <= 12; month++) {
            if (month == 1) {
                System.out.println("\nJanuary " + year);
                days = 31;
            } else if (month == 2) {
                System.out.println("February " + year);
                if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
                    days = 29;
                } else {
                    days = 28;
                }
            } else if (month == 3) {
                System.out.println("March " + year);
                days = 31;
            } else if (month == 4) {
                System.out.println("April " + year);
                days = 30;
            } else if (month == 5) {
                System.out.println("May " + year);
                days = 31;
            } else if (month == 6) {
                System.out.println("June " + year);
                days = 30;
            } else if (month == 7) {
                System.out.println("July " + year);
                days = 31;
            } else if (month == 8) {
                System.out.println("August " + year);
                days = 31;
            } else if (month == 9) {
                System.out.println("September " + year);
                days = 30;
            } else if (month == 10) {
                System.out.println("October " + year);
                days = 31;
            } else if (month == 11) {
                System.out.println("November " + year);
                days = 30;
            } else {
                System.out.println("December " + year);
                days = 31;
            }
            System.out.println("Sun Mon Tue Wed Thu Fri Sat");

            for (int i = 1; i < startDay; i++) {
                System.out.print("    ");
            }
            for (int day = 1; day <= days; day++) {
                System.out.printf("%2d  ", day);
                if ((day + startDay - 1) % 7 == 0) {
                    System.out.println();
                }
            }
            System.out.println("\n");
            startDay = (startDay + days) % 7;
            if (startDay == 0) {
                startDay = 7;
            }
        }
    }
}
