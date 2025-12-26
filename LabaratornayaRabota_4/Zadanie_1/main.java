package LabaratornayaRabota_4.Zadanie_1;

public class main {

    public static void main(String[] args) {
        Drawing drawing = new Drawing(5);

        drawing.addShape(new Circle(2));
        drawing.addShape(new Square(3));
        drawing.addShape(new Triangle(4, 5));
        System.out.println(drawing);

        System.out.println("Кругов: " + drawing.countCircles());
        System.out.println("Квадратов: " + drawing.countSquares());
        System.out.println("Треугольников: " + drawing.countTriangles());

        Shape last = drawing.popShape();
        System.out.println("Удалили фигуру: " + last);

        System.out.println(drawing);

    }

}

