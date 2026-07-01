
//Ask the user to enter number and sum of even Numbers up to that number.
import java.util.Scanner;

public class SumOfEvenNumber {
     public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter Number: ");
            int num = scanner.nextInt();
            int sum = 0;
            for (int i = 2; i <= num; i+=2) {
                if (i<num-1) {
                    sum+=i;
                     System.out.print(i+"+");
                }
                else{
                    sum+=i;
                    System.out.print(i);
                }
            }
            System.out.print("="+sum);
        }
    }
}
