import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Give the number of minutes: ");

        int mins = sc.nextInt();

        sc.close();
        
        int yearUnit = 60 * 24 * 365;

        int years = mins / yearUnit;

        int days = (mins % yearUnit) / (60 * 24);

        System.out.println("\n" + mins + " minutes is approximately " + years + " years and " + days + " days");

    }
}
