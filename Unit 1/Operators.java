/*Operators in java */
public class Operators 
{
    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        // Arithmetic Operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // Relational Operators
        System.out.println("a is greater than b: " + (a > b));
        System.out.println("a is equal to b: " + (a == b));

        // Logical Operators
        System.out.println("Logical AND: " + (a > 10 && b < 20));
        System.out.println("Logical OR: " + (a > 10 || b > 20));
        System.out.println("Logical NOT: " + (!(a > b)));
    }
}
