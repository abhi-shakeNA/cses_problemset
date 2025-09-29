import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();
        scanner.close();

        int repeatitionLength = 0;
        int maxRepetition = 0;
        char previousChar = input.charAt(0);
        for (int i = 0; i < input.length(); i++) {
            char currentChar = input.charAt(i);
            if (currentChar == previousChar) {
                repeatitionLength++;
            }
            else {
                repeatitionLength = 1;
            }
            previousChar = currentChar;
            maxRepetition = Math.max(maxRepetition, repeatitionLength);
        }

        System.out.println(maxRepetition);
    }
}
