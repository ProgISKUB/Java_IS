package LabaratornayaRabota_2.Zadanie_4;

import java.util.Random;

public class main {

        public static void main(String[] args) {
        int n = 4;
        int[][] a = new int[n][n];
        Random r = new Random();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = r.nextInt(199) - 99;
            }
        }

        System.out.println("Матрица:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        int min = a[0][0];
        int max = a[0][0];
        int minIndex = 0;
        int maxIndex = 0;

        for (int i = 1; i < n; i++) {
            int value = a[i][i];
            if (value < min) {
                min = value;
                minIndex = i;
            }
            if (value > max) {
                max = value;
                maxIndex = i;
            }
        }

        int sum = minIndex + maxIndex;

        System.out.println("Сумма номеров = " + sum);

    }

}
