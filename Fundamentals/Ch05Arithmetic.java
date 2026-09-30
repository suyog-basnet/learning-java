public class Ch05Arithmetic {
    public static void main(String[] args) {
        // Arithmetic operators

        int x = 10;
        int y = 3;
        int z;

        // z = x + y;
        // z = x - y;
        // z = x * y;
        // z = x / y;
        z = x % y;

        System.out.println(z);


        // Augmented assignment operators
        // x += y;
        // x -= y;
        // x *= y;
        // x /= y;
        x %= y;

        System.out.println(x);

        // Increment and decrement operators
        y++;
        // y--;
        // ++y;
        System.out.println(y);


        // Operator precedence (P-E-M-D-A-S)
        double result = 3 + 4 * (7-5) / 2.0;
        System.out.println(result);




    }
}
