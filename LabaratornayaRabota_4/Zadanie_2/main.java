package LabaratornayaRabota_4.Zadanie_2;

public class main {

    public static void main(String[] args) {
        ComplexNumber z1 = new ComplexNumber(2, 3);
        ComplexNumber z2 = new ComplexNumber(4, -5);

        ComplexNumber z3 = z1.multiply(z2);

        System.out.println("z1 = " + z1);
        System.out.println("z2 = " + z2);
        System.out.println("z1 * z2 = " + z3);

    }

}

