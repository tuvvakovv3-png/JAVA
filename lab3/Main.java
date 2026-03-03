import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] A = new double[12]; // 12 нақты санға арналған массив
        double product = 1.0;
        boolean hasNegative = false; // Теріс сан бар-жоғын тексеру үшін
        System.out.println("12 нақты санды енгізіңіз:");
        for (int i = 0; i < 12; i++) {
            System.out.print("A[" + i + "] = ");
            A[i] = sc.nextDouble();
        }
        for (int i = 0; i < 12; i++) {
            if (A[i] < 0) {
                product *= A[i];
                hasNegative = true;
            }
        }
        if (hasNegative) {
            System.out.println("Теріс элементтердің көбейтіндісі: " + product);
        } else {
            System.out.println("Массивте теріс элементтер жоқ.");
        }
    }
}