import java.util.Scanner;

public class Q2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students to check: ");

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student ID: ");
            int id = sc.nextInt();
            boolean isLucky = false;
            for (int j = 0; j <= id; j++) {
                if (Math.pow(2, j) == id) {
                    isLucky = true;
                    break;
                }
            }
            if (isLucky) {
                System.out.println("Lucky ID");
            } else {
                System.out.println("Not Lucky");
            }
        }

        sc.close();
        
    }

}


