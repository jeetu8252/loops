
//Ask the user to enter a number and print all numbers between 1 to n that are divisible
//by both 3 and 5.
import java.util.Scanner;

public class DivisibleBy3And5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ente Number: ");
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print(i + " ");
            }

        }
    }
}
