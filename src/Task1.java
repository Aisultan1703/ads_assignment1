import java.util.Scanner;

public class Task1 {
    static int calls = 0;

    static int sumDigits(int n, int b) {
        calls++;

        if (n < b) {
            return n;
        }

        return n % b + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int b = sc.nextInt();

        if (n < 0 || b < 2) {
            System.out.println("Invalid input");
            return;
        }

        System.out.println("Result: " + sumDigits(n, b));
        System.out.println("Calls: " + calls);
    }
}