import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] B = new int[15]; // 15 элементтен тұратын B массиві
        int sum = 0;
        System.out.println("15 бүтін санды енгізіңіз:");
        // Массивті толтыру
        for (int i = 0; i < 15; i++) {
            System.out.print("B[" + i + "] = ");
            B[i] = sc.nextInt();
        }
        // Оң элементтердің (0-ден үлкен) қосындысын есептеу
        for (int i = 0; i < 15; i++) {
            if (B[i] > 0) { // Оң сан екенін тексеру
                sum += B[i];
            }
        }
        System.out.println("Оң элементтердің қосындысы: " + sum);
    }
