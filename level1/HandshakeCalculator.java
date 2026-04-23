import java.util.Scanner;
public class HandshakeCalculator {

    public int calculateHandshakes(int numberOfStudents) {
        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;
        return handshakes;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();

        HandshakeCalculator obj = new HandshakeCalculator();
        int result = obj.calculateHandshakes(numberOfStudents);

        System.out.println("Maximum Handshakes = " + result);

        scanner.close();
    }
}
