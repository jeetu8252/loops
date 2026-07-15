
import java.util.Scanner;

public class AlphabetAusingStar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter row: ");
        int row=sc.nextInt();
        for (int i = 0; i < row; i++) {
    
            for (int j = 0; j <= row/2; j++) {
              if (i==0 || j==0 || j==row/2 || i==row/2) {
                if (i==0 && (j==0 || j==row/2)) {
                    System.out.print("  ");
                }else{
                    System.out.print("* ");
                }
                 
              }else{
               System.out.print("  ");
              }
              
            } 
            System.out.println();
        }
    }
}
