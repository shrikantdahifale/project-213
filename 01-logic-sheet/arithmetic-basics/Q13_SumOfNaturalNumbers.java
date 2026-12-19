import java.util.Scanner;

public class Q13_SumOfNaturalNumbers {
    
    // Approach 1 : 0(1) Formula
    public static long sumUsingFormula(long n) {
        return n * (n + 1) / 2;
    }

    //Approach 2: O(N) Loop
    public static long sumUsingLoop(long n) {
        long sum = 0;
        for (long i = 1; i <= n; i++){
            sum += i;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        long n = sc.nextLong();

        if (n < 0) {
            System.out.println("N must be a non-negative integer.");
        }else {   
            System.out.println("Sum (Formula O(1)) = " + sumUsingFormula(n));
            System.out.println("Sum (Loop O(N)) = " + sumUsingLoop(n));
        }
        sc.close();
    }
}