
import java.util.Scanner;


// Ask the user to enter a number and print squares of number from 1 to n. 
public class PrintSquare {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num=in.nextInt();
        for (int i =1; i <=num; i++) {
            System.out.print(i*i+" ");
        }
    }
}
