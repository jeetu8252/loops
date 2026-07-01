

import java.util.Scanner;

// print number from 1 to n;
public class PrintNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter Number: ");
        int number = input.nextInt();
        for (int i = 1; i <= number; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        // print Even number from 1 to 10;
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                System.out.print(i + "  ");
            }

        }
        input.close();
    }
}
