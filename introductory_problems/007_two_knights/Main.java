import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextInt();

        for (long k = 1; k <= n; k++) {
            System.out.println((k * k * (k * k - 1) / 2) - (4 * (k - 1) * (k - 2)));
        }
    }
}
