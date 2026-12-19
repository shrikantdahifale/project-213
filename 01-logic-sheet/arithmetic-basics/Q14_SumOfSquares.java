import java.util.Scanner;

public class Q14_SumOfSquares {

    // Approch 1: O(1) Formula
    public static long sumOfSquaresFormula(long n) {
        return n * (n + 1) * (2 * n + 1) / 6;
    }

    //Approach 2: O(N) Loop
    public static long sumOfSquaresLoop(long n) {
        long sum = 0;
        for (long i = 1; i <= n; i++) {
            sum += i * i;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        long n = sc.nextLong();

        if(n < 0){
            System.out.println("N must be a non-negative integer.");
        }else{
            System.out.println("Sum of Squares (Formula O(1)) = " + sumOfSquaresFormula(n));
            System.out.println("Sum of Squares (Loop O(N)) = " + sumOfSquaresLoop(n)); 
        }
        sc.close();
    }
}