package LabaratornayaRabota_4.Zadanie_4;

public class main {
    public static void main(String[] args) {
        Point p = new Point(3, 4);
        System.out.println("Точка 2D: " + p);
        System.out.println("Угол 2D (рад): " + p.getAngle());

        Point3D p3 = new Point3D(3, 4, 5);
        System.out.println("Точка 3D: " + p3);
        System.out.println("Угол 3D (рад): " + p3.getAngle3D());
    }
}

