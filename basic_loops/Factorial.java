
// Ask the user to enter a number and print factorial of that number. 
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Number For factorial: ");
        int num = scanner.nextInt();
        int fact = 1;
        for (int i = num; i >= 1; i--) {
            fact *= i;
            if (i == 1) {
                System.out.print(i + "=" + fact);
            } else {
                System.out.print(i + "*");
            }
            scanner.close();
        }

    }
}
