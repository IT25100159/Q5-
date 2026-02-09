public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {

        Calculator cal = new Calculator();

        int exp1_part1 = cal.multiply(3, 4);
        int exp1_part2 = cal.multiply(5, 7);
        int exp1_sum = cal.add(exp1_part1, exp1_part2);
        int result1 = cal.square(exp1_sum);

        int exp2_part1 = cal.square(cal.add(4, 7));
        int exp2_part2 = cal.square(cal.add(8, 3));
        int result2 = cal.add(exp2_part1, exp2_part2);

        // Output
        System.out.println("Result of (3 * 4 + 5 * 7)^2 = " + result1);
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 = " + result2);
    }
}
