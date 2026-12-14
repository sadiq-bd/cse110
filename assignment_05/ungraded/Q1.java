import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Message: ");

        String msg = sc.nextLine();

        System.out.print("Key: ");

        String key = sc.nextLine();

        sc.close();

        int len = msg.length();

        if (len < key.length())
            len = key.length();

        for (int i = 0; i < len; i++) {
            if (i < msg.length())
                System.out.print(msg.charAt(i));
            if (i < key.length())
                System.out.print(key.charAt(i));
        }

        System.out.println();


    }
}


