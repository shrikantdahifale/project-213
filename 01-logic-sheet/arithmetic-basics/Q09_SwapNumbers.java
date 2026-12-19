import java.util.Scanner;

public class Q09_SwapNumbers {
    // Approach 1: using a temporary variable
    public static void swapWithTemp(int a, int b){
        int temp = a;
        a = b;
        b = temp;
        System.out.println("With temp  -> a =" + a + ", b = " + b);
    }
    //Approach 2 : Without temporary variable (Arithmetic)
    public static void swapWithoutTempArithmetic(int a, int b) {
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("Without temp (Arithmetic)  -> a = " + a + ", b = " + b);
    }
    // Approach 3: Without temporary variable (Bitwise XOR - no overflow)
    public static void swapWithoutTempXor(int a, int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("Without temp (XOR)     -> a = " + a + ", b = " + b);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();

        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();

        System.out.println("before swap  -> a = " + a + ", b = " + b);
        swapWithTemp(a, b);
        swapWithoutTempArithmetic(a, b);
        swapWithoutTempXor(a, b);

        sc.close();

    }
}