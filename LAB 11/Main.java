import java.util.Scanner;

class PowerCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Негізгі санды енгізіңіз (x): ");
        double x = scanner.nextDouble();

        System.out.print("Дәрежені енгізіңіз (y): ");
        double y = scanner.nextDouble();

        double result = Math.pow(x, y);

        System.out.println("Нәтиже: " + x + "^" + y + " = " + result);

        scanner.close();
    }
}