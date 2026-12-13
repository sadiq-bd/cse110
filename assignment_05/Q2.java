import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        sc.close();

        String rev = "";
        String vowels = "";

        int A = 65, E = 69, I = 73, O = 79, U = 85;
        int a = A + 32, e = E + 32, i = I + 32, o = O + 32, u = U + 32;

        for (int idx = 0; idx < s.length(); idx++) {

            char ch = s.charAt(idx);
            int chCode = (int) ch;

            if (
                chCode == A || chCode == E || chCode == I || chCode == O || chCode == U
                || chCode == a || chCode == e || chCode == i || chCode == o || chCode == u
            ) {
                vowels += ch;
            }

        }

        String vowelsRev = "";

        for (int idx = vowels.length() - 1; idx >= 0; idx--) {
            vowelsRev += vowels.charAt(idx);
        }

        int vowelsRevIdx = 0;

        for (int idx = 0; idx < s.length(); idx++) {

            char ch = s.charAt(idx);
            int chCode = (int) ch;

            if (
                chCode == A || chCode == E || chCode == I || chCode == O || chCode == U
                || chCode == a || chCode == e || chCode == i || chCode == o || chCode == u
            ) {
                rev += vowelsRev.charAt(vowelsRevIdx++);
            } else {
                rev += ch;
            }

        }

        System.out.println(rev);

    }
}


