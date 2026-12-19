import java.util.Scanner;

public class Q16_MultiplicationTable {

    public static void printTable(int n, int limit){
        for (int i = 1; i <= limit; i++){
            long product = (long) n * i;
            System.out.printf("%d x %2d = %d%n", n, i, product);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number (N): ");
        int n = sc.nextInt();

        System.out.print("Enter Table limit (e.g., 10): ");
        int limit = sc.nextInt();

        if (limit <= 0) {
            System.out.println("Limit must be a positive integer.");
        }else {
            printTable(n, limit);
        }
        sc.close();
    }

}