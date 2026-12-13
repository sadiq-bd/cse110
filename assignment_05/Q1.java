import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Message: ");

        String msg = sc.nextLine();

        sc.close();

        int max = 0;

        for (int i = 0; i < msg.length(); i++) {

            char ch = msg.charAt(i);
            int chCode = (int)ch;

            if (chCode >= 48 && chCode <= 57) {
                int num = chCode - 48;
                
                if (i + 1 < msg.length()) {
                    char nextCh = msg.charAt(i + 1);
                    int nextChCode = (int) nextCh;

                    if (nextChCode >= 48 && nextChCode <= 57) {
                        int nextNum = nextChCode - 48;
                        
                        int wholeNum = num * 10 + nextNum;

                        if (wholeNum > max) {
                            max = wholeNum;
                        }
                    }
                }
            }

        }

        System.out.print("2-Digit PIN: " + max + "\n");

    }
}


