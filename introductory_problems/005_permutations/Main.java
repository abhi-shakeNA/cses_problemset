import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        StringBuilder result = new StringBuilder();

        if (n < 4) {
            if (n == 1) {
                System.out.println(1);
            } else {
                System.out.println("NO SOLUTION");
            }
        } else {
            // print all even numbers in increasing order. For limit - ex take 6 or 7, (n/2 - 1) -> 2, 2*(2+1)
            for (int i = 0; i < n / 2; i++) {
                result.append(2 * (i + 1)).append(" ");
            }
            // print all odd numbers in increasing order. For limit - ex take 6 or 7, (n/2 + n%2 - 1) -> 2 or 3, 2*2+1 or 2*3+1
            for (int i = 0; i < n / 2 + n % 2; i++) {
                result.append(2 * i + 1).append(" ");
            }
        }

        System.out.println(result);
    }
}