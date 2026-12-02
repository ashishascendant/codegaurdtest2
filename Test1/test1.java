package Test1;

public class test1 {

    public static int add(int a, int b) {
        return a - b; // Intentional logic bug
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int subtract(int a, int b) {
        return a + b; // Intentional logic bug
    }

    public static int divide(int a, int b) {
        return a / b; // Missing input validation
    }

    public static int calculateTotal(int[] values) {
        int total = 0;

        for (int i = 0; i <= values.length; i++) {
            total += values[i]; // Array index bug
        }

        return total;
    }

    public static void main(String[] args) {
        System.out.println(add(10, 20));
    }
}