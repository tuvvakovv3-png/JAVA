import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] C = new double[25]; // 25 элементтен тұратын C массиві
        double product = 1.0;
        boolean hasPositive = false; // Оң сан бар-жоғын бақылау

        System.out.println("25 нақты санды енгізіңіз:");

        // Массивті толтыру
        for (int i = 0; i < 25; i++) {
            System.out.print("C[" + i + "] = ");
            C[i] = sc.nextDouble();
        }

        // Оң элементтердің (> 0) көбейтіндісін есептеу
        for (int i = 0; i < 25; i++) {
            if (C[i] > 0) {
                product *= C[i];
                hasPositive = true;
            }
        }

        // Нәтижені шығару
        if (hasPositive) {
            System.out.println("Оң элементтердің көбейтіндісі: " + product);
        } else {
            System.out.println("Массивте оң элементтер жоқ.");
        }
    }
}