package LabaratornayaRabota_2.Zadanie_1;

import java.util.Random;

public class main {

    public static void main(String[] args) {

        int[] numbers = new int[10];
        Random random = new Random();

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(199) - 99;
        }

        System.out.println("Массив:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();

        double[] reciprocalNumbers = CreateReciprocalFraction(numbers);

        System.out.println("Обратный массив:");
        for (int i = 0; i < reciprocalNumbers.length; i++) {
            System.out.print(reciprocalNumbers[i] + " ");
        }

        System.out.println();

        int limit = 30;

        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < limit) {
                count++;
            }
        }

        int[] small = new int[count];
        int[] index = new int[count];

        int j = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < limit) {
                small[j] = numbers[i];
                index[j] = i;
                j++;
            }
        }

        System.out.println("Элементы < " + limit + ":");
        for (int i = 0; i < small.length; i++) {
            System.out.print(small[i] + " ");
        }

        System.out.println();

        System.out.println("Номера:");
        for (int i = 0; i < index.length; i++) {
            System.out.print(index[i] + 1 + " ");
        }

        System.out.println();

    }

        public static double[] CreateReciprocalFraction ( int[] numbers){

            double[] result = new double[numbers.length];

            for (int i = 0; i < numbers.length; i++) {
                try {
                    if (numbers[i] == 0) {
                        throw new ArithmeticException();
                    }
                    result[i] = 1.0 / numbers[i];
                } catch (ArithmeticException e) {
                    System.out.println("Деление на ноль, i = " + i);
                    result[i] = 0;
                }
            }
            return result;
        }


    }
