public class Calculator {
    public void add(int a, int b) {
        System.out.println("Addition of two integers: " + (a + b));
    }
    public void add(double a, double b) {
        System.out.println("Addition of two doubles: " + (a + b));
    }
    public void add(String a, String b) {
        System.out.println("Addition of two strings: " + (a + b));
    }
    public void add(int a) {
        System.out.println("Addition of one integer: " + (a + 1));
    }
    public void add(double a) {
        System.out.println("Addition of one double: " + (a + 1));
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.add(5, 10);
        calculator.add(5.5, 10.5);
        calculator.add("Hello, ", "World!");
        calculator.add(5);
        calculator.add(5.5);
    }
}