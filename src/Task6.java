import java.util.Scanner;

public class Task6 {
    static long calls = 0;
    static long moves = 0;
    static long disk3 = 0;

    static void hanoi(int n, char from, char to, char temp) {
        calls++;

        if (n == 0) {
            return;
        }

        hanoi(n - 1, from, temp, to);

        System.out.println("disk " + n + ": " + from + " -> " + to);

        moves++;

        if (n == 3) {
            disk3++;
        }

        hanoi(n - 1, temp, to, from);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
            return;
        }

        try {
            hanoi(n, 'A', 'C', 'B');

            System.out.println("Moves: " + moves);
            System.out.println("Calls: " + calls);
            System.out.println("Disk 3 moves: " + disk3);
        } catch (StackOverflowError e) {
            System.out.println("Recursion is too deep");
        }
    }
}