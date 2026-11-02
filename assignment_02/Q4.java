import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {

        System.out.print("Enter 3 side of triangle one by one: \n");

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        sc.close();

        if (a == b && b == c) {
            System.out.println("This is a Equilateral triangle");
        } else if (a == b || b == c || c == a) {
            System.out.println("This is a Isosceles triangle");
        } else {
            System.out.println("This is a Scalene triangle");
        }
    }
}
