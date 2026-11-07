import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();


        while (n > 0) {
            String fm = "%d, ";
            if (n < 10) {
                fm = "%d\n";
            }
            System.out.printf(
                fm,
                n % 10
            );
            n = (n - n % 10) / 10;
        }
    }
}


