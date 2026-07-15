
//Ask the user to enter number and check if it is Armstrong Number.
import java.util.Scanner;
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num = scanner.nextInt();
        int digit = 0;
        int sum=0;
        int temp=num;
        while (temp != 0) {
            temp /= 10;
            digit++;
        }
        temp=num;
      while (temp>0) {
        int rem=temp%10;
        int pow=1;
        for (int i = 1; i <=digit; i++) {
            pow=pow*rem;
        }
        sum+=pow;
        temp/=10;
      }
      if (sum==num) {
        System.out.println("Armstrong number.");
      }
      else{
        System.out.println("Not Armstrong Number.");
      }
    }
}
