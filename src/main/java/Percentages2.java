import java.util.Scanner;

public class Percentages2 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter first double value: ");
            double num1 = input.nextDouble();
            
            System.out.print("Enter second double value: ");
            double num2 = input.nextDouble();
            
            computePercent(num1, num2);
            computePercent(num2, num1);
        }
    }

    public static void computePercent(double a, double b) {
        double percent = (a / b) * 100;
        System.out.println(a + " is " + percent + " percent of " + b);
    }
}
