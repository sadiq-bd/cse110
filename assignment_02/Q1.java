import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {

        System.out.print("Enter a number: ");

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.close();

        if (num % 5 == 0 && num % 7 == 0) {
            System.out.println("Invalid: Divisible by both");
        } else if (num % 5 == 0) {
            System.out.println("Divisible by 5 Only");
        } else if (num % 7 == 0) {
            System.out.println("Divisible by 7 Only");
        } else {
            System.out.println("No");
        }
    }
}
