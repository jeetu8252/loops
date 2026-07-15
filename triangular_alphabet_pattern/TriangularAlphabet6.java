import java.util.Scanner;

public class TriangularAlphabet6 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {     
                System.out.print("Enter row: ");
                int row=scanner.nextInt();
                for (int i = 1; i <= row; i++) {
                    for (int j =i; j >= 1 ; j--) {
                        System.out.print((char)(65+j-1)+" ");
                    }
                    System.out.println();
                }
        }
    }
}
