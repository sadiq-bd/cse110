import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        sc.close();

        int wl = 0;

        int idx = str.length();

        while (idx > 0) {

            idx--;

            if (str.charAt(idx) == ' ') {
                if (wl < 1) {
                    continue;
                } else {
                    break;
                }  
            }

            wl++;
        }

        System.out.println(wl);

    }
}


