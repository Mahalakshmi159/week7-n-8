import java.util.Scanner;

public class RecursiveSum {

   
    public static int recursiveSum(int n) {
        if (n == 1)
            return 1;
        return n + recursiveSum(n - 1);
    }

   
    public static int formulaSum(int n) {
        return (n * (n + 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        int recursiveResult = recursiveSum(n);
        int formulaResult = formulaSum(n);

        System.out.println("Recursive Sum = " + recursiveResult);
        System.out.println("Formula Sum = " + formulaResult);

        if (recursiveResult == formulaResult)
            System.out.println("Both results are equal");
        else
            System.out.println("Mismatch");

        scanner.close();
    }
}
