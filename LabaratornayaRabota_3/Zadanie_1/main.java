package LabaratornayaRabota_3.Zadanie_1;

public class main {
    public static void main(String[] args) {

        Show s1 = new Show("Иванов", "Новости", "Вечерние новости", 1);
        Show s2 = new Show("Петров", "Кино", "Фильм", 2);
        Show s3 = new Show("Сидоров", "Утро", "Утреннее шоу", 1);

        Show[] arr = {s1, s2, s3};

        GroupShow group = new GroupShow(1, arr);

        System.out.println(group);

        group.addShow(new Show("Автор", "Спорт", "Про спорт", 3));

        group.removeShowByName("Кино");

        group.sortByName();

        System.out.println(group);

    }

}

