public class calculator {

    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        int add = a + b;
        int subtract = a - b;
        int multiply = a * b;

        System.out.println("Addition: " + add);
        System.out.println("Subtraction: " + subtract);
        System.out.println("Multiplication: " + multiply);
        if (b != 0) {
            int divide = a / b;
            System.out.println("Division: " + divide);
        } else {
            System.out.println("Division: Cannot divide by zero!");
        }
    }
}