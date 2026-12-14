import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("input s = ");

        String s = sc.nextLine();

        sc.close();

        int sum = 0;

        for (int i = 0; i < s.length() - 1; i++) {

            int diff = (int)s.charAt(i) - (int)s.charAt(i + 1);

            if (diff < 1) {
                diff *= -1;
            }

            sum += diff;

        }

        if (sum % 5 == 0) {
            System.out.println("Hurray! The mysterious traveler is going home!!");
        } else {
            System.out.println("Oh no!! The mysterious traveler will be stuck on the island!!");
        }


    }
}
