package LabaratornayaRabota_1.Zadanie_1;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Введите x: ");
        double x = sc.nextDouble();


        System.out.print("Введите y: ");
        double y = sc.nextDouble();


        double proizv = x * y;
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("x * y = " + proizv);


        if (proizv > 100) {
            double result = 2 * x * x * x;
            System.out.println("Произведение > 100");
            System.out.println("2 * x^3 = " + result);
        } else {
            System.out.println("Произведение <= 100");
        }


    }
}
