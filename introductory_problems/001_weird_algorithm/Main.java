import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Long n = scanner.nextLong();
        scanner.close();

        // Print the sequence
        while (n != 1) {
            System.out.print(n + " ");
            if (n % 2 == 0) {
                n = n / 2;  // If even, divide by 2
            } else {
                n = n * 3 + 1;  // If odd, multiply by 3 and add 1
            }
        }
        System.out.print(1);  // Print the final 1
        System.out.println(); // Add newline at the end
    }
}