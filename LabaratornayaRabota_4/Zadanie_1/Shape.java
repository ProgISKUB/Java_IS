package LabaratornayaRabota_4.Zadanie_1;

public abstract class Shape {

    private String name;

    public Shape() {
        name = "Фигура";
    }

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract double getArea();

    public String toString() {
        return "Название = " + name + ", площадь = " + getArea();
    }
}

