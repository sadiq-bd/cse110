import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String pwd = sc.nextLine();

        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;

        for (int i = 0; i < pwd.length(); ++i) {
            char ch = pwd.charAt(i);
            int ccode = (int) ch;

            if (ccode >= 65 && ccode <= 90) {
                hasUpper = true;
            } else if (ccode >= 97 && ccode <= 122) {
                hasLower = true;
            } else if (ccode >= 48 && ccode <= 57) {
                hasDigit = true;
            } else {
                hasSpecial = true;
            }
            
        }

        if (pwd.length() > 8 && hasUpper && hasLower && hasDigit && hasSpecial) {
            System.out.println("True");
            return;
        }

        System.out.println("False");

    }
}


