package LabaratornayaRabota_4.Zadanie_1;

public class Drawing {

    private Shape[] shapes;
    private int count;

    public Drawing() {
        shapes = new Shape[10];
        count = 0;
    }

    public Drawing(int size) {
        shapes = new Shape[size];
        count = 0;
    }

    public Shape[] getShapes() {
        return shapes;
    }

    public int getCount() {
        return count;
    }

    public Shape getShape(int index) {
        if (index >= 0 && index < count) {
            return shapes[index];
        }
        return null;
    }

    public void setShape(int index, Shape shape) {
        if (index >= 0 && index < count) {
            shapes[index] = shape;
        }
    }

    public boolean addShape(Shape shape) {
        if (count >= shapes.length) {
            return false;
        }
        shapes[count] = shape;
        count++;
        return true;
    }

    public Shape popShape() {
        if (count == 0) {
            return null;
        }
        Shape s = shapes[count - 1];
        shapes[count - 1] = null;
        count--;
        return s;
    }

    public int countCircles() {
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (shapes[i] instanceof Circle) {
                c++;
            }
        }
        return c;
    }

    public int countSquares() {
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (shapes[i] instanceof Square) {
                c++;
            }
        }
        return c;
    }

    public int countTriangles() {
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (shapes[i] instanceof Triangle) {
                c++;
            }
        }
        return c;
    }

    public double getTotalArea() {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum = sum + shapes[i].getArea();
        }
        return sum;
    }

    public String toString() {
        String s = "Рисунок: количество фигур = " + count +
                ", общая площадь = " + getTotalArea() + "\n";
        for (int i = 0; i < count; i++) {
            s = s + shapes[i].toString() + "\n";
        }
        return s;
    }
}


