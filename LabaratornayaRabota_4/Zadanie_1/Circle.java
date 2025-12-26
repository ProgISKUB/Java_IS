package LabaratornayaRabota_4.Zadanie_1;

public class Circle extends Shape {

    private double radius;

    public Circle() {
        super("Круг");
        radius = 0;
    }

    public Circle(double radius) {
        super("Круг");
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public String toString() {
        return "Круг: радиус = " + radius + ", площадь = " + getArea();
    }
}

