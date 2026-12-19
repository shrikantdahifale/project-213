import java.util.Scanner;

public class Q10_SimpleCompoundInterest{
    public static double calculateSimpleInterest(double principle, double rate, double time){
        return(principle * rate * time) / 100.0;
    }
    public static double calculateCompoundInterest(double principle, double rate, double time){
        double amount = principle * Math.pow(1.0 + (rate / 100.0), time);
        return amount - principle;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal (P): ");
        double principal = sc.nextDouble();

        System.out.print("Enter Annual Rate % (R): ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time in years (T): ");
        double time = sc.nextDouble();

        if (principal < 0 || rate < 0 || time < 0) {
            System.out.println("Principal, rate, and time must be non-negative.");
        }else{
            double si = calculateSimpleInterest(principal, rate, time);
            double ci = calculateCompoundInterest(principal, rate, time);

            System.out.printf("Simple Interest (SI) = %.2f%n", si);
            System.out.printf("Compound Interest (CI) = %.2f%n",ci);
        }

        sc.close();
    }
}