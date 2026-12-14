import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        sc.close();

        String reversed = "";

        int wStart = 0;
        int wEnd = str.length() - 1;
        for (int i = str.length() - 1; i > -1; --i) {
            char ch = str.charAt(i);

            wStart = i + 1;
            if (ch != ' ' && i != 0) {
                continue;
            }

            if (i == 0) wStart = i;

            for (int j = wStart; j <= wEnd; j++) {
                reversed += str.charAt(j);
            }

            if (i != 0) {
                reversed += " ";
            }

            wEnd = i - 1;
        }

        System.out.println(reversed);

    }
}
