import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {

        int unitRate = 15;

        Scanner sc = new Scanner(System.in);

        System.out.print("Age: ");
        int age = sc.nextInt();

        System.out.print("Electricity Consumed: ");
        int ecUnit = sc.nextInt();

        sc.close();

        double bill = 0;
        double discount = 0;
        double scharge = 0;

        if (age <= 18) {
            bill = unitRate * ecUnit;
            discount = bill * (20.0 / 100);
            bill = bill - discount;
        } else if (age <= 60) {
            bill = unitRate * ecUnit;
        } else {
            bill = unitRate * ecUnit;
            discount = bill * (10.0 / 100);
            bill = bill - discount;
        }

        if (ecUnit > 100) {
            scharge = bill * (5.0 / 100);
            bill = bill + scharge;
        }

        System.out.println("Final Bill: " + bill + " Taka");
        
    }
}