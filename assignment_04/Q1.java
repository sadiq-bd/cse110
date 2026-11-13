import java.util.Scanner;

public class Q1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of Weeks, W: ");

        int W = sc.nextInt();

        sc.close();

        int STRL = 0;

        for (int i = 1; i <= W; i++) {
            int workload = 0;
            for (int j = 1; j <= i; j++) {
                workload += j;
            }
            STRL -= workload;
        }
        
        System.out.println("STRL= " + STRL);
        
    }

}


