package LabaratornayaRabota_4.Zadanie_3;

public class Point {

    private int x;
    private int y;

    public Point() {
        x = 0;
        y = 0;
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double distanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }

    public boolean isInRectangle(Point topLeft, Point bottomRight) {
        if (x >= topLeft.getX() && x <= bottomRight.getX()) {
            if (y >= topLeft.getY() && y <= bottomRight.getY()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInCircle(Point center, double radius) {
        int dx = x - center.getX();
        int dy = y - center.getY();
        double dist = Math.sqrt(dx * dx + dy * dy);
        return dist <= radius;

    }

    public String toString() {
        return "(" + x + "," + y + ")";
    }

}
