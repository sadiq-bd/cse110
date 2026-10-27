import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = 2, b = 5, c = 8, d;

        d = ( 2 * b * (c - a) / 3 ) + 7;
        
        System.out.println(d);

        sc.close();
    }
}
