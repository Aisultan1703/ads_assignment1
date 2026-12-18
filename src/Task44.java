import java.util.Scanner;

public class Task44 {
    static long calls = 0;

    static long G(long p, long q, int n) {
        calls++;

        if (n == 0) {
            return p;
        }

        if (n == 1) {
            return q;
        }

        return G(p, q, n - 1) + G(p, q, n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
            return;
        }

        try {
            System.out.println("Result: " + G(p, q, n));
            System.out.println("Calls: " + calls);
        } catch (StackOverflowError e) {
            System.out.println("Recursion is too deep");
        }
    }
}