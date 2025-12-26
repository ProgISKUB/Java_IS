package LabaratornayaRabota_2.Zadanie_3;

   import java.util.Random;

public class main {

    public static void main(String[] args) {

        int n = 4;
        int m = 5;

        int[][] a = new int[n][m];
        Random r = new Random();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = r.nextInt(199) - 99;
            }
        }

        System.out.println("Матрица:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        int row = 2;

        int min = a[row][0];
        for (int j = 1; j < m; j++) {
            if (a[row][j] < min) {
                min = a[row][j];
            }
        }

        row = row + 1;

        System.out.println("Минимум в строке " + row + " = " + min);

    }

}

