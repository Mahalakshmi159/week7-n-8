import java.util.Scanner;

public class SimpleInterestCalculator {
    public double calculateSimpleInterest(double principal, double rate, double time) {
        double simpleInterest = (principal * rate * time) / 100;
        return simpleInterest;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double principal = scanner.nextDouble();

        System.out.print("Enter Rate: ");
        double rate = scanner.nextDouble();

        System.out.print("Enter Time: ");
        double time = scanner.nextDouble();

        SimpleInterestCalculator obj = new SimpleInterestCalculator();
        double result = obj.calculateSimpleInterest(principal, rate, time);

        System.out.println("Simple Interest = " + result);

        scanner.close();
    }
}
