package LabaratornayaRabota_1.Zadanie_2;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Введите x: ");
        double x = sc.nextDouble();


        System.out.print("Введите y: ");
        double y = sc.nextDouble();


        double min = Math.min(x, y);
        double result = Math.pow(min,8);

        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("min(x, y) = " + min);
        System.out.println("min^8 = " + result);

    }

}
