import java.util.*;

/*
 * ДЗ №3
 * 1) Создать массив с набором слов (10-20 слов, должны встречаться повторяющиеся).
 * Найти и вывести список уникальных слов, из которых состоит массив. Посчитать, сколько раз встречается каждое слово.
 *
 * 2) Написать простой класс Телефонный Справочник, который хранит в себе список фамилий и телефонных номеров.
 * В этот телефонный справочник с помощью метода add() можно добавлять записи, а с помощью методы get() искать номер телефона по фамилии.
 * Следует учесть, что под одной фамилией может быть несколько телефонов (в случае однофамильцев),
 * тогда при запросе такой фамилии должны выводиться все телефоны. Не забыть про использование интерфейса.
 */

public class Main {

    public static void main(String[] args) {
        System.out.println("1) Массив слов");

        String[] words = {
                "Ява", "коллекции", "HashMap", "массив", "коллекции",
                "List", "Set", "массив", "ArrayList", "HashMap",
                "TreeSet", "java", "JAVA", "коллекции", "Map",
                "List", "массив"
        };

        // Уникальные, по порядку появления
        Set<String> unique = new LinkedHashSet<>();
        // Подсчёт
        Map<String, Integer> freq = new LinkedHashMap<>();

        for (String w : words) {
            unique.add(w);
            // Метод подсчёта
            int old = freq.getOrDefault(w, 0);
            freq.put(w, old + 1);
        }

        System.out.println("Уникальные слова (" + unique.size() + " шт.): " + unique);
        System.out.println("Количество:");
        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue());
        }

        System.out.println();
        System.out.println("2) Телефонный справочник");

        // Используем интерфейс
        PhoneBook phoneBook = new SimplePhoneBook();

        // Данные
        phoneBook.add("Иванов", "+7-900-111-22-33");
        phoneBook.add("Петров", "+7-900-222-33-44");
        phoneBook.add("Иванов", "+7-900-111-00-00"); // второй номер Иванова
        phoneBook.add("Сидоров", "+7-900-333-44-55");
        phoneBook.add("Петров", "+7-900-222-55-66"); // второй номер Петрова

        // Поиск
        printPhones(phoneBook, "Иванов");
        printPhones(phoneBook, "Петров");
        printPhones(phoneBook, "Сидоров");
        printPhones(phoneBook, "Кузнецов"); // не найден
    }

    // Печатаем результат get()
    private static void printPhones(PhoneBook pb, String surname) {
        List<String> phones = pb.get(surname);
        if (phones.isEmpty()) {
            System.out.println(surname + ": записей не найдено.");
        } else {
            System.out.println(surname + ": " + phones);
        }
    }
}

/* Задание 2: интерфейс и реализация справочника */

// Интерфейс по условию: add() и get()
interface PhoneBook {
    void add(String surname, String phone);
    List<String> get(String surname);
}

// Реализация
class SimplePhoneBook implements PhoneBook {

    // LinkedHashMap — чтобы выводить телефоны в порядке добавления
    private final Map<String, List<String>> data = new LinkedHashMap<>();

    @Override
    public void add(String surname, String phone) {
        List<String> phones = data.computeIfAbsent(surname, k -> new ArrayList<>());
        phones.add(phone);
    }

    @Override
    public List<String> get(String surname) {
        List<String> phones = data.get(surname);
        if (phones == null) {
            // пустой список
            return Collections.emptyList();
        }
        // Возвращаем копию
        return new ArrayList<>(phones);
    }
}