import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Names of the spells:\n");

        String longest = "";

        while (true) {

            String spell = sc.nextLine();

            if (spell.equals("stop")) {
                break;
            }

            String filtered = "";

            for (int i = 0; i < spell.length(); i++) {
                char ch = spell.charAt(i);
                int chCode = (int) ch;
                
                if (chCode >= 65 && chCode <= 90) {
                    filtered += ch;
                }

                if (chCode >= 97 && chCode <= 122) {
                    filtered += (char)(chCode - 32);
                }
            }

            if (longest.length() < filtered.length()) {
                longest = filtered;
            }

        }

        sc.close();

        int power = 0;

        for (int i = 0; i < longest.length(); i++) {
            power += (int)longest.charAt(i);
        }

        System.out.println("Largest Spell : " + longest);
        System.out.println("Power Level : " + power);

    }
}


