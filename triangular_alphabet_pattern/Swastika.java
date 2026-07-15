
import java.util.Scanner;

public class Swastika {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter row: ");
        int row =sc.nextInt();
        int  mid=row/2;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < row; j++) {
              if ((i==mid && j>=0) || (j==mid && i>=0) || (j==0 && i<=mid-1) || 
              (i==0 && j>=mid) || (j==row-1 && i>=mid) || i==row-1 && j<=mid-1) {
                System.out.print("* ");
              } else {
                System.out.print("  ");
              } 
            }
            System.out.println();
        }
    }
}
