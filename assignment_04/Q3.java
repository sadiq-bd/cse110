import java.util.Scanner;

public class Q3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");

        int days = sc.nextInt();

        for (int day = 1; day <= days; day++) {
            System.out.printf("Enter sales for Day %d:\n", day);
            double sales = 0;
            int tax_p = 0;
            for (int j = 1; j <= 3; j++) {
                sales += sc.nextInt();
            }
            if (sales >= 500) {
                tax_p = 10;
            } else if (sales >= 200) {
                tax_p = 5;
            } else {
                tax_p = 2;
            }

            System.out.printf(
                "Day %d: Total Sales with Tax: %.1f\n", 
                day,
                sales + sales * (tax_p / 100.0)
            );
        }

        sc.close();

    }

}


