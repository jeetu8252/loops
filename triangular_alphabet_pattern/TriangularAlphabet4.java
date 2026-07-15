import java.util.Scanner;

public class TriangularAlphabet4 {
     public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
        System.out.print("Enter row: ");
        int row=sc.nextInt();
        for (int i = row; i >= 1; i--) {
               
              for (int j =i ; j <= row; j++) {
                System.out.print((char)(65+i-1)+" ");
            }
            System.out.println();
        }
    }
}
