package TheoryMid;

public class TwinPrimes {

    public static void main(String[] args) {
        for (int i = 1; i < 100; i++) {
            if (i > 2 && prime(i) == true && prime(i - 2) == true) {
                System.out.printf("(%2d,%2d)%n", i - 2, i);
            }
        }

    }

    public static boolean prime(int n) {
        int count = 0;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                count++;
                break;
            }
        }
        return (count==0);
    }
}
