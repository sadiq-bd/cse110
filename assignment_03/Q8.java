import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();

        int pos = 0, neg = 0;

        for (int i = 0; i < n; i++) {
            System.out.printf("Enter number %d: ", i + 1);
            if (sc.nextInt() >= 0) {
                pos++;
                continue;
            }
            neg++;
        }

        sc.close();

        System.out.println(
            pos + " Non-negative Numbers\n" +
            neg + " Negative Numbers\n"
        );

    }
}


