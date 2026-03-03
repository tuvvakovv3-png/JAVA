import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] A = new int[20]; // 20 элементке арналған массив
        int sum = 0;
        System.out.println("20 бүтін санды енгізіңіз:");
        // Массив элементтерін толтыру
        for (int i = 0; i < 20; i++) {
            System.out.print("A[" + i + "] = ");
            A[i] = sc.nextInt();
        }
        // Теріс элементтердің қосындысын есептеу
        for (int i = 0; i < 20; i++) {
            if (A[i] < 0) {
                sum += A[i];
            }
        }
        System.out.println("Теріс элементтердің қосындысы: " + sum);
    }
}
