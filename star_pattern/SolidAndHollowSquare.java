
import java.util.Scanner;
public class SolidAndHollowSquare {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter row: ");
        int row=sc.nextInt();
        System.out.println("solid Square: ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < row; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("Hollow Square: ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < row; j++) {
                if (i==0 || j==0 || j==row-1 || i==row-1) {
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
