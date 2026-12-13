import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Fan Message: ");

        String msg = sc.nextLine();

        sc.close();

        String madrid = "madrid", bayern = "bayern";
        int madridCount = 0, bayernCount = 0;

        String close = "close", destroy = "destroy";

        String sentiment = "Hard to read the fan sentiment";

        for (int i = 0; i < msg.length(); i++) {

            char ch = msg.charAt(i);
            int chCode = (int)ch;

            if (ch == '!' || ch == ' ' || ch == '.') {
                continue;
            }

            if (chCode < 97) {
                chCode += 32;
                ch = (char)chCode;
            }

            if (ch == madrid.charAt(0) && i + madrid.length() <= msg.length()) {
                int j = 0;
                for (; j < madrid.length(); j++) {
                    char nextCh = msg.charAt(i + j);
                    int nextChCode = (int)nextCh;
                    if (nextChCode < 97) {
                        nextChCode += 32;
                        nextCh = (char)nextChCode;
                    }
                    if (madrid.charAt(j) != nextCh) {
                        break;
                    }
                }
                if (j == madrid.length())
                    madridCount++;
            } else if (ch == bayern.charAt(0) && i + bayern.length() <= msg.length()) {
                int j = 0;
                for (; j < bayern.length(); j++) {
                    char nextCh = msg.charAt(i + j);
                    int nextChCode = (int)nextCh;
                    if (nextChCode < 97) {
                        nextChCode += 32;
                        nextCh = (char)nextChCode;
                    }
                    if (bayern.charAt(j) != nextCh) {
                        break;
                    }
                }
                if (j == bayern.length())
                    bayernCount++;
            }


            if (ch == close.charAt(0) && i + close.length() <= msg.length()) {
                int j = 0;
                for (; j < close.length(); j++) {
                    char nextCh = msg.charAt(i + j);
                    int nextChCode = (int)nextCh;
                    if (nextChCode < 97) {
                        nextChCode += 32;
                        nextCh = (char)nextChCode;
                    }
                    if (close.charAt(j) != nextCh) {
                        break;
                    }
                }
                if (j == close.length())
                    sentiment = "Fan expect a close match";
            }
            
            if (ch == destroy.charAt(0) && i + destroy.length() <= msg.length()) {
                int j = 0;
                for (; j < destroy.length(); j++) {
                    char nextCh = msg.charAt(i + j);
                    int nextChCode = (int)nextCh;
                    if (nextChCode < 97) {
                        nextChCode += 32;
                        nextCh = (char)nextChCode;
                    }
                    if (destroy.charAt(j) != nextCh) {
                        break;
                    }
                }
                if (j == destroy.length())
                    sentiment = "Fan expects a dominating victory!";
            }


        }

        if (madridCount == bayernCount) {
            System.out.println("Neutral");
        } else if (madridCount > bayernCount) {
            System.out.println("Madrid Supporter");
        } else {
            System.out.println("Bayern Supporter");
        }

        System.out.println(sentiment);

    }
}


