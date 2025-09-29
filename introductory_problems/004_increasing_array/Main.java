import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        scanner.close();

        long result = minOperations(arr);
        System.out.println(result);
    }

    public static Long minOperations(int[] arr) {
        long operations = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                operations += (long) arr[i - 1] - arr[i];
                arr[i] = arr[i - 1];
            }
        }
        return operations;
    }
}