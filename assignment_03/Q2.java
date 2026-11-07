import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Please Enter number of Herbs (H): ");
        int herbs = sc.nextInt();
        System.out.print("Please Enter number of Crystals (C): ");
        int crystals = sc.nextInt();
        sc.close();

        int i = 1;
        herbs -= 3;
        crystals -= 2;

        while (herbs >= 0 && crystals >= 0) {
            System.out.printf("Potion-%d created\n", i);
            System.out.printf("Remaining Herbs: %d, Remaining Crystals: %d\n", herbs, crystals);
            herbs -= 3;
            crystals -= 2;
            i++;
        }

        System.out.printf("Potions Created: %d\n", i - 1);

        if ((i - 1) % 2 == 0) {
            System.out.println("Stable Elixir");
        } else {
            System.out.println("Volatile Elixir");
        }
    }
}


