
// Ask the user to enter a number and print the sum of digits.
import java.util.Scanner;
public class SumOfDigit {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter Number: ");
       int number=sc.nextInt();
       int sum=0;
       while (number>0) {
        sum+=number%10;
        number/=10;
       }
       System.out.println("Sum of Digit: "+sum);
    }
}
