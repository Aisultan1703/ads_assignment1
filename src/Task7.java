import java.util.Scanner;

public class Task7 {
    static long calls = 0;
    static long choiceCalls = 0;
    static long count = 0;

    static void permutation(String result, String str) {
        calls++;

        if (str.length() == 0) {
            System.out.println(result);
            count++;
            return;
        }

        choose(result, str, 0);
    }

    static void choose(String result, String str, int i) {
        choiceCalls++;

        char ch = str.charAt(i);

        if (str.indexOf(ch) == i) {
            String remaining = str.substring(0, i)
                    + str.substring(i + 1);

            permutation(result + ch, remaining);
        }

        if (i + 1 < str.length()) {
            choose(result, str, i + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        try {
            permutation("", str);

            System.out.println("Permutations: " + count);
            System.out.println("Calls: " + calls);
            System.out.println("Choice calls: " + choiceCalls);
            System.out.println("Total calls: " + (calls + choiceCalls));
        } catch (StackOverflowError e) {
            System.out.println("Recursion is too deep");
        }
    }
}