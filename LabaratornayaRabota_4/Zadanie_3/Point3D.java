package LabaratornayaRabota_4.Zadanie_3;

public class Point3D extends Point {

    private int z;

    public Point3D() {
        super();
        z = 0;
    }

    public Point3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public void setLocation(int x, int y, int z) {
        super.setLocation(x, y);
        this.z = z;
    }

    public void setLocation(int x, int y) {
        super.setLocation(x, y);
        z = 0;
    }

    public int getZ() {
        return z;
    }

    public String toString() {
        return "(" + getX() + "," + getY() + "," + z + ")";
    }

    public double distanceFromOrigin() {
        return Math.sqrt(getX() * getX() + getY() * getY() + z * z);
    }

    public boolean isInBox(Point3D corner1, Point3D corner2) {
        int minX = Math.min(corner1.getX(), corner2.getX());
        int maxX = Math.max(corner1.getX(), corner2.getX());
        int minY = Math.min(corner1.getY(), corner2.getY());
        int maxY = Math.max(corner1.getY(), corner2.getY());
        int minZ = Math.min(corner1.getZ(), corner2.getZ());
        int maxZ = Math.max(corner1.getZ(), corner2.getZ());

        if (getX() >= minX && getX() <= maxX) {
            if (getY() >= minY && getY() <= maxY) {
                if (z >= minZ && z <= maxZ) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isInSphere(Point3D center, double radius) {
        int dx = getX() - center.getX();
        int dy = getY() - center.getY();
        int dz = z - center.getZ();
        double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
        return dist <= radius;
            }

}

