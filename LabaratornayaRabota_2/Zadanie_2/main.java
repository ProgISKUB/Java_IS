package LabaratornayaRabota_2.Zadanie_2;

public class main {
    public static void main(String[] args) {
        int[] x = {5, -3, 0, -10, 7, -1, 4, -8};

        System.out.println("x:");
        for (int i = 0; i < x.length; i++) {
            System.out.print(x[i] + " ");
        }
        System.out.println();

        int count = 0;
        for (int i = 0; i < x.length; i++) {
            if (x[i] < 0) {
                count++;
            }
        }

        int[] y = new int[count];
        int j = 0;
        for (int i=0; i < x.length; i++) {
            if (x[i] < 0) {
                y[j] = x[i] * 2;
                j++;
            }
        }

        for (int i = 0; i < y.length - 1; i++) {
            int minIndex = i;
            for (int k = i +1; k < y.length; k++) {
                if (y[k] < y[minIndex]) {
                    minIndex = k;
                }
            }
            int temp = y[i];
            y[i] = y[minIndex];
            y[minIndex] = temp;
        }

        System.out.println("y:");
        for (int i = 0; i < y.length; i++) {
            System.out.print(y[i] + " ");
        }
        System.out.println();
    }
}
