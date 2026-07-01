
// Ask the user to enter a number and check if it is palindrome Number.
import java.util.Scanner;

public class PalindromeNumber {
      public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ente Number: ");
        int n = scanner.nextInt();
        int rev=0;
        int temp=n;
        while (temp>0) {
            int rem=temp%10;
            rev=rev*10+rem;
            temp/=10;
        }
        if (n==rev) {
            System.out.print("Palindrome Number.");
        }
        else{
            System.out.print("Not Palindrome Number.");
        }
    }
}
