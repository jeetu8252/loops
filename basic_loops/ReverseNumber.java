
//Ask the user to enter a number and print reverse of the number.
import java.util.Scanner;
public class ReverseNumber {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter Number: ");
       int number=sc.nextInt();
       int[] rev=new int[20];
       int i=0;
       while (number>0) {
        rev[i++]=number%10;
        number/=10;
       }
       for (int j = 0; j < i; j++) {
        System.out.print(rev[j]);
       }
    }
}
