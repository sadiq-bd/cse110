import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();

        int sum = 1;

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }

        String isPrime = " ";
        if (sum > 1 || n <= 1) {
            isPrime = " not ";
        }
        System.out.println(n + " is" + isPrime + "a prime number");

        String isPerfect = " ";
        if (sum != n || n <= 1) {
            isPerfect = " not ";
        }
        System.out.println(n + " is" + isPerfect + "a perfect number");

    }
}


