import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        sc.close();

        String altered = "";

        boolean lastUpper = true;

        for (int i = 0; i < str.length(); ++i) {
            char ch = str.charAt(i);
            int ccode = (int) ch;

            if (ch == '.') {
                altered += (char) ccode;
                lastUpper = true;
                continue;
            }

            boolean isUpper = ccode >= 65 && ccode <= 90;
            boolean isLower = ccode >= 97 && ccode <= 122;
            if (isUpper || isLower) {
                if (lastUpper) {
                    if (isUpper)
                        ccode += 32;
                    lastUpper = false;
                } else {
                    if (isLower)
                        ccode -= 32;
                    lastUpper = true;
                }
            }

            altered += (char) ccode;

        }

        System.out.println(altered);

    }
}
