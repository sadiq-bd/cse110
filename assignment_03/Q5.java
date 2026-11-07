import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.printf("Enter the N-digit vault code: ");
        int code = sc.nextInt();
        sc.close();

        int N = 1;
        int divider = 1;

        int tmp = code;
        while (tmp > 9) {
            tmp /= 10;
            N++;
            divider *= 10;
        }

        int remainder = code;

        for (int i = N; i > 0; i--) {
            String comma = ", ";
            if (i < 2) {
                comma = "\n";
            }
            System.out.print((remainder / divider) + comma);
            remainder = remainder % divider;
            divider /= 10;
        }

    }
}


