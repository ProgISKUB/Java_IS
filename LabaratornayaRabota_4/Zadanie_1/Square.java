package LabaratornayaRabota_4.Zadanie_1;

public class Square extends Shape {

    private double side;

    public Square() {
        super("Квадрат");
        side = 0;
    }

    public Square(double side) {
        super("Квадрат");
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }

    public double getArea() {
        return side * side;
    }

    public String toString() {
        return "Квадрат: сторона = " + side + ", площадь = " + getArea();
    }

}

