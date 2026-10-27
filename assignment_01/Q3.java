public class Q3 {
    public static void main(String[] args) {
        int stdId = 1000054943;

        int lastDigit = stdId % 10;
        int secondLastDigit = ((stdId % 100) - lastDigit) / 10;

        System.out.println(
            "Last digit:     " + lastDigit + "\n" + 
            "2nd last digit: " + secondLastDigit
        );
    }
}
