package LabaratornayaRabota_3.Zadanie_1;

public class GroupShow {
    private int id;
    private Show[] shows;

    public GroupShow() {
        id = 0;
        shows = new Show[0];
    }

    public GroupShow(int id, Show[] shows) {
        this.id = id;
        this.shows = shows;
    }

    public int getId() {
        return id;
    }

    public Show[] getShows() {
        return shows;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setShows(Show[] shows) {
        this.shows = shows;
    }

    public Show getShow(int index) {
        if (index >= 0 && index < shows.length) {
            return shows[index];
        }
        return null;
    }

    public void setShow(int index, Show show) {
        if (index >= 0 && index < shows.length) {
            shows[index] = show;
        }
    }

    public void addShow(Show show) {
        Show[] newArr = new Show[shows.length + 1];
        for (int i = 0; i < shows.length; i++) {
            newArr[i] = shows[i];
        }
        newArr[shows.length] = show;
        shows = newArr;
    }

    public void removeShowByName(String name) {
        int count = 0;
        for (int i = 0; i < shows.length; i++) {
            if (!shows[i].getName().equals(name)) {
                count++;
            }
        }
        Show[] newArr = new Show[count];
        int j = 0;
        for (int i = 0; i < shows.length; i++) {
            if (!shows[i].getName().equals(name)) {
                newArr[j] = shows[i];
                j++;
            }
        }
        shows = newArr;
    }

    public void sortByName() {
        for (int i = 0; i < shows.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < shows.length; j++) {
                if (shows[j].getName().compareTo(shows[min].getName()) < 0) {
                    min = j;
                }
            }
            Show tmp = shows[i];
            shows[i] = shows[min];
            shows[min] = tmp;
        }
    }

    public String toString() {
        String result = "GroupShow{id=" + id + ", shows=\n";
        for (int i = 0; i < shows.length; i++) {
            result = result + "  " + shows[i].toString() + "\n";
        }
        result = result + "}";
        return result;
    }
}

