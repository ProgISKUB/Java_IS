package LabaratornayaRabota_1.Zadanie_3;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        double Y, F;

        Scanner sc = new Scanner(System.in);
        System.out.print("Введите x: ");
        double x = sc.nextDouble();

        if (x <= -3) {
            Y = Math.pow(x,3) + 1;
            F = Math.exp(x + 1);
        } else if (x > -3 && x <= 0) {
            Y = 1 + Math.pow(2, Math.tan(x));
            F = Math.pow(x, 4);
        } else {
            double tanX = Math.tan(x);
            Y = Math.pow(1/tanX,2);
            F = Math.pow(tanX,1.0/5.0);
        }

        System.out.println("x = " + x);
        System.out.println("Y = " + Y);
        System.out.println("F = " + F);

    }

}
