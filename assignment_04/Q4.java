import java.util.Scanner;

public class Q4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of Members: ");

        int members = sc.nextInt();

        for (int m = 1; m <= members; m++) {
            System.out.printf("Exercises for Member-%d: ", m);
            
            int exCount = sc.nextInt();

            if (exCount > 3) {
                exCount = 3;
                System.out.println("(Can't do more than 3 exercise)");
            }

            double rawSum = 0;
            double calSum = 0;
            int lessThan200 = 0;
            
            for (int ex = 1; ex <= exCount; ex++) {
                System.out.printf("Exercise-%d: ", ex);
                int cal = sc.nextInt();
                rawSum += cal;
                if (cal < 200) {
                    lessThan200++;
                }
                if (cal > 350) {
                    // 50% bonus
                    cal += cal * 0.5;
                }
                calSum += cal;
            }

            double rawAvg = rawSum / exCount;

            if (exCount == lessThan200) {
                // 10% penalty
                calSum -= calSum * 0.1;
            }

            if (rawAvg > 400) {
                // flat 50 bonus for each exercise
                calSum += 50 * exCount;
            }

            double calAvg = calSum / exCount;

            System.out.printf(
                "Average calories earned per day for Member-%d: %.3f\n", 
                m,
                calAvg
            );
        }

        sc.close();

    }

}
