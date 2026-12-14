import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String encoded = sc.nextLine();

        sc.close();

        String decoded = "";

        for (int i = 0; i < encoded.length(); i++) {

            char ch = encoded.charAt(i);
            int chCode = (int) ch;

            if (chCode >= 48 && chCode <= 57) {
                int n = chCode - 48;
                char letter = encoded.charAt(i + 2);

                for (int j = 0; j < n; j++) {
                    decoded += letter;
                }
            }


        }

        System.out.println(decoded);


    }
}


