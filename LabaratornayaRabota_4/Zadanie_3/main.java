package LabaratornayaRabota_4.Zadanie_3;

public class main {
    public static void main(String[] args) {

        Point p = new Point(7, 7);
        System.out.println("Точка 2D: " + p);
        System.out.println("Расстояние до (0,0): " + p.distanceFromOrigin());

        Point3D p3 = new Point3D(7, 6, 2);
        System.out.println("Точка 3D: " + p3);
        System.out.println("Расстояние до (0,0,0): " + p3.distanceFromOrigin());

        Point topLeft = new Point(0, 0);
        Point bottomRight = new Point(10, 10);
        System.out.println("2D точка внутри прямоугольника: " + p.isInRectangle(topLeft, bottomRight));

        Point center2D = new Point(0, 0);
        System.out.println("2D точка внутри окружности r=10: " + p.isInCircle(center2D, 10));

        Point3D c1 = new Point3D(0, 0, 0);
        Point3D c2 = new Point3D(10, 10, 10);
        System.out.println("3D точка внутри параллелепипеда: " + p3.isInBox(c1, c2));

        Point3D center3D = new Point3D(0, 0, 0);
        System.out.println("3D точка внутри сферы r=10: " + p3.isInSphere(center3D, 10));
    }

}

