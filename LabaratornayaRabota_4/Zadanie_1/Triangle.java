package LabaratornayaRabota_4.Zadanie_1;

public class Triangle extends Shape {

    private double base;
    private double height;

    public Triangle() {
        super("Треугольник");
        base = 0;
        height = 0;
    }

    public Triangle(double base, double height) {
        super("Треугольник");
        this.base = base;
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getArea() {
        return 0.5 * base * height;
    }

    public String toString() {
        return "Треугольник: основание = " + base +
                ", высота = " + height +
                ", площадь = " + getArea();
    }

}

