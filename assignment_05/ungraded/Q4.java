import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int health = 100;

        for (int i = 0; i < 5; ++i) {
            String spell = sc.nextLine();

            int ascii = 0;
            for (int j = 0; j < spell.length(); j++) {
                ascii += (int)spell.charAt(j);
            }

            if (spell.length() < 3) {
                health += 10;
            } else {
                if (ascii % 2 == 0) {
                    health += 25;
                } else {
                    health -= 50;
                }
            }

            if (ascii % 3 == 0) {
                health += 10;
            }


        }
            
        if (health > 200) {
            health = 200;
        }

        if (health <= 0) {
            System.out.println("You Won");
        } else {
            System.out.println("You Lost");
        }

    }
}


