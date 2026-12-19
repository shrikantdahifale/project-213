import java.util.Scanner;

public class Q12_TemperatureConversion{

    public static double celsiusToFahrenheit(double celsius){
        return (celsius * 9.0 / 5.0) + 32.0;
    }
    public static double fahrenheitToCelsius(double fahrenheit){
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("1. celsius to Fahrenheit");
        System.out.println("2. fahrenheit to celsius");
        System.out.print(" Choose conversion (1 or 2): ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter temperature in Celsius: ");
            double celsius = sc.nextDouble();
            double fahrenheit = celsiusToFahrenheit(celsius);
            System.out.printf("Temperature in Fahrenheit: %.2f °F%n", fahrenheit);
        }else if (choice == 2){
            System.out.printf("Enter temperature in Fahrenheit: ");
            double fahrenheit = sc.nextDouble();
            double celsius = fahrenheitToCelsius(fahrenheit);
            System.out.printf("Temperature in Celsius  = %.2f °C%n", celsius);
        }else{
            System.out.println("Invalid choice. Please enter 1 or 2.");
        }
        sc.close();
    }
}   