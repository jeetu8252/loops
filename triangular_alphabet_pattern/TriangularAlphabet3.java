import java.util.Scanner;

public class TriangularAlphabet3 {

    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
        System.out.print("Enter row: ");
        int row=sc.nextInt();
        for (int i = 1; i <= row ; i++) {
               
              for (int j =0 ; j < i; j++) {
                System.out.print((char)(65+j)+" ");
            }
            System.out.println();
        }
    }
}

