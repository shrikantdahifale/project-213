import java.util.Scanner;

public class Q15_Factorial {
    public static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer (N): ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        }else if (n > 20) {
            System.out.println("Overflow: N > 20 exceeds 64-bit long range (use BigInteger).");
        }else{
            System.out.println(n + "! = " + factorial(n));
        }
        sc.close();
    }
}