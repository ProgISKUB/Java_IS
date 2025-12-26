package LabaratornayaRabota_3.Zadanie_1;

public class Show {
    private String author;
    private String name;
    private String description;
    private int periodType;

    public Show() {
        author = "";
        name = "";
        description = "";
        periodType = 1;
    }

    public Show(String author, String name, String description, int periodType) {
        this.author = author;
        this.name = name;
        this.description = description;
        this.periodType = periodType;
    }

    public String getAuthor() {
        return author;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getPeriodType() {
        return periodType;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPeriodType(int periodType) {
        this.periodType = periodType;
    }

    public String toString() {
        return "Show{" +
                "author='" + author + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", periodType=" + periodType +
                '}';
    }
}

