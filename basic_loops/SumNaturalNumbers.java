
//Ask the user to enter a number and print sum of first N Natural Number.
import java.util.Scanner;

public class SumNaturalNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter Number: ");
            int num = scanner.nextInt();
            int sum = 0;
            for (int i = 1; i <= num; i++) {
                sum += i;
                if (num == i) {
                    System.out.print(i + "=");
                } else {
                    System.out.print(i + "+");
                }
            }
            System.out.println(sum);

        }
    }
}
