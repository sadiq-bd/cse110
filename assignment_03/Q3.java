import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Energy (E): ");
        int E = sc.nextInt();
        System.out.print("Number of River (N): ");
        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {
            System.out.printf("Enter River Distance D%d: ", i + 1);
            int D = sc.nextInt();
            if (D > 5) {
                E -= D / 2;
            } else {
                E -= 2;
            }

            if (E < 0) {
                System.out.println("Tired at River " + (i+1));
                break;
            }

            if (i == N - 1) {
                System.out.println(
                    "All Done\n" +
                    E + " energy Left"
                );
            }
        }
        sc.close();

    }
}


