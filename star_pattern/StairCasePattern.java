import java.util.Scanner;

public class StairCasePattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter row: ");
        int row=sc.nextInt();
        for (int i = 1; i <= row; i++) {
            int k = (i % 2 != 0) ? i + 1 : i;
            for (int j = 0; j < k; j++) {
                  System.out.print("* ");
            }
            System.out.println();
        }
        
    }
}
