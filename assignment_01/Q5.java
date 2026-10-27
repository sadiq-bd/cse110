public class Q5 {
    public static void main(String[] args) {
        
        double a = 4.9, b = 9.5, c;

        c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        
        System.out.println(
            "Sin(A) = " + (a / c) + "\n" +
            "Cos(A) = " + (b / c) + "\n" +
            "Sin(B) = " + (b / c) + "\n" +
            "Cos(B) = " + (a / c) + "\n"
        );

    }
}
