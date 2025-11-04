package TheoryMid;


public class Overload {

    public static void main(String[] args) {
        calculateArea(4.50);
        calculateArea(4);
        calculateArea(4.50,5.60);
    }

    public static void calculateArea(double num) {
        double area = Math.pow(num, 2);
        System.out.printf("The area of square is: %.2f\n", area);
    }

    public static void calculateArea(double num, double num2) {
        double area = num * num2;
        System.out.printf("The area of rectangle is: %.2f\n", area);
    }

    public static void calculateArea(int num) {
        double area = (22.0 / 7) * Math.pow(num, 2);
        System.out.printf("The area of circle is: %.2f\n", area);
    }
}
