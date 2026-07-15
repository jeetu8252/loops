
import java.util.Scanner;

public class Table {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter Number: ");
            int num=scanner.nextInt();
            for (int i = 1; i <=10; i++) {
                System.out.println(num+" * "+i+" ="+num*i);
            }
            scanner.close();
        }
        
    }
}
