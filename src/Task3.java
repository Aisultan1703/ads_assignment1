import java.util.Scanner;

public class Task3 {
    static int calls1 = 0;
    static int calls2 = 0;

    static long power1(long a, int n, int m) {
        calls1++;

        if (n == 0) {
            return 1 % m;
        }

        return (a * power1(a, n - 1, m)) % m;
    }

    static long power2(long a, int n, int m) {
        calls2++;

        if (n == 0) {
            return 1 % m;
        }

        long half = power2(a, n / 2, m);
        long result = (half * half) % m;

        if (n % 2 == 1) {
            result = (result * a) % m;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (n < 0 || m <= 0) {
            System.out.println("Invalid input");
            return;
        }

        a = Math.floorMod(a, (long) m);

        try {
            System.out.println("Result 1: " + power1(a, n, m));
            System.out.println("Calls 1: " + calls1);
        } catch (StackOverflowError e) {
            System.out.println("Stack overflow in power1");
        }

        System.out.println("Result 2: " + power2(a, n, m));
        System.out.println("Calls 2: " + calls2);
    }
}