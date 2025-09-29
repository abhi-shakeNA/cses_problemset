import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();

        long totalSum = n * (n + 1) / 2;

        if (totalSum % 2 != 0) {
            System.out.println("NO");
            return;
        }

        System.out.println("YES");

        long targetSum = totalSum / 2;
        List<Long> set1 = new ArrayList<>();
        List<Long> set2 = new ArrayList<>();

        for (long k = n; k > 0; k--) {
            if (targetSum >= k) {
                set1.add(k);
                targetSum -= k;
            } else {
                set2.add(k);
            }
        }

        // Print Set 1
        System.out.println(set1.size());
        StringBuilder sb1 = new StringBuilder();
        for (long num : set1) {
            sb1.append(num).append(" ");
        }
        System.out.println(sb1.toString().trim()); // .trim() removes the trailing space

        // Print Set 2
        System.out.println(set2.size());
        StringBuilder sb2 = new StringBuilder();
        for (long num : set2) {
            sb2.append(num).append(" ");
        }
        System.out.println(sb2.toString().trim());
    }
}