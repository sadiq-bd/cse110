import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount the customer need to pay(Taka)");
        int need = sc.nextInt();
        System.out.println("Enter the amount, customer gave(Taka)");
        int gave = sc.nextInt();
        sc.close();

        int change = gave - need;

        if (change == 0) {
            System.out.println("The returned amount is 0 taka.");
        } else if (change < 0) {
            System.out.println("Please pay " + (-1 * change) + " taka more.");
        } else {
            int note_100 = 0;
            int note_50 = 0;
            int note_20 = 0;
            int note_10 = 0;
            int note_5 = 0;
            int note_2 = 0;
            int note_1 = 0;

            int changeLeft = change;

            while (changeLeft > 0) {
                if (changeLeft >= 100) {
                    note_100++;
                    changeLeft -= 100;
                } else if (changeLeft >= 50) {
                    note_50++;
                    changeLeft -= 50;
                } else if (changeLeft >= 20) {
                    note_20++;
                    changeLeft -= 20;
                } else if (changeLeft >= 10) {
                    note_10++;
                    changeLeft -= 10;
                } else if (changeLeft >= 5) {
                    note_5++;
                    changeLeft -= 5;
                } else if (changeLeft >= 2) {
                    note_2++;
                    changeLeft -= 2;
                } else {
                    note_1++;
                    changeLeft -= 1;
                }
            }
            

            System.out.print(
                "The returned amount is "+change+" taka.\n" +
                "100 taka note: "+note_100+"\n" +
                "50 taka note: "+note_50+"\n" +
                "20 taka note: "+note_20+"\n" +
                "10 taka note: "+note_10+"\n" +
                "5 taka coin: "+note_5+"\n" +
                "2 taka coin: "+note_2+"\n" + 
                "1 taka coin: "+note_1+"\n"
            );
        }
    }
}
