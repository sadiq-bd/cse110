import java.util.Scanner;

public class Q3 {
        public static void main(String[] args) {

        System.out.print("Enter 3 numbers one by one: \n");

        Scanner sc = new Scanner(System.in);
        float num1 = sc.nextFloat();
        float num2 = sc.nextFloat();
        float num3 = sc.nextFloat();
        sc.close();

        float min = num1;
        float max = num1;

        if (num2 > max) {
            max = num2;   
        }
        
        if (num3 > max) {
            max = num3;
        }

        if (num2 < min) {
            min = num2;
        }

        if (num3 < min) {
            min = num3;
        }

        System.err.println("Maximum number is " + max);
        System.err.println("Minimum number is " + min);

    }
}
