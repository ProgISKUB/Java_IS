package LabaratornayaRabota_4.Zadanie_4;

public class Point3D extends Point {

    private double z;

    public Point3D() {
        super();
        z = 0;
    }

    public Point3D(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    public void setLocation(double x, double y, double z) {
        super.setLocation(x, y);
        this.z = z;
    }

    public double getZ() {
        return z;
    }

    public String toString() {
        return "(" + getX() + "," + getY() + "," + z + ")";
    }

    public double getAngle3D() {
        double r = Math.sqrt(getY() * getY() + z * z);
        return Math.atan2(r, getX());
    }
}

