public class CalculatorFull {
    // make all the operations with only int and double and overloading
    public void add(int a, int b) {
        System.out.println("Addition of two integers: " + (a + b));
    }
    public void add(double a, double b) {
        System.out.println("Addition of two doubles: " + (a + b));
    }
    public void add(int a) {
        System.out.println("Addition of one integer: " + (a + 1));
    }
    public void add(double a) {
        System.out.println("Addition of one double: " + (a + 1));
    }
}
