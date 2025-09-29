import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        Long sumOfNNaturalNumbers = (long) n * (n + 1) / 2;

        Long sumOfInputNumbers = 0L;
        for (int i = 0; i < n - 1; i++) {
            sumOfInputNumbers += scanner.nextInt();
        }

        System.out.println(sumOfNNaturalNumbers - sumOfInputNumbers);
    }
}