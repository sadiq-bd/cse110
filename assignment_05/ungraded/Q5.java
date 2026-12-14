import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String encoded = sc.nextLine();
        String decoded = "";

        for (int i = 0; i < encoded.length(); ++i) {
            char ch = encoded.charAt(i);
            int ccode = (int)ch;

            if (
                ccode >= 65 && ccode <= 90 
                || ccode >= 97 && ccode <= 122
                || ch == '+'
                || ch == '-'
                || ch == '#'
                || ch == '%'
                || ch == '.'
            ) {
                if (ch == '+') {
                    decoded += decoded.charAt(decoded.length() - 1);
                } else if (ch == '-') {
                    decoded += " ";
                } else if (ch == '#') {
                    decoded += "\n";
                } else if (ch == '%') {
                    for (int j = 0; j < 3; ++j) {
                        decoded += encoded.charAt(i+1);
                    }
                } else if (ch == '.') {
                    break;
                } else {
                    decoded += ch;
                }
            }
        }

        System.out.println(decoded);
    }
}


