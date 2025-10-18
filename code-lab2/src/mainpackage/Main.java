package mainpackage;
import studentpackage.Student;
import java.io.*;   // для роботи з файлами
import java.util.*; // для зчитування даних з консолі, проходження по списку, видалення об'єктів

public class Main {

    private static final String FILE_NAME = "students.txt"; // ім'я файлу для зчитування даних

    // Методи роботи з даними
    // метод для виведення студентів вказаного факультету
    public static void pokazatyZaFakultet(List<Student> students, String fakultet) {
        System.out.println("\n--- Студенти факультету '" + fakultet + "' ---");
        int kilkist = 0;
        for (Student s : students) {
            // перевіряємо, чи належить студент до вказаного факультету
            if (s.getZnachennyaFakultet().equalsIgnoreCase(fakultet)) { // використовуємо гетер
                                                // equalsIgnoreCase() — порівнює рядки без урахування регістру
                // якщо так — виводимо інформацію про студента
                System.out.println(s);
                kilkist++;
            }
        }
        if (kilkist == 0) {
            System.out.println("\n! Немає студентів факультету " + fakultet);
        }
        else {
            System.out.println("\nКількість студентів факультету: " + kilkist);
        }
    }

    // метод для виведення студентів народжених після вказаного року
    public static void pokazatyPisljaRoku(List<Student> students, int rik) {
        System.out.println("\n--- Студенти народжені після " + rik + " ---");
        int kilkist = 0;
        for (Student s : students) {
            try {
                String[] parts = s.getZnachennyaDataNarodzhennya().split("\\.");    // ств. масив рядків
                                                                        // split("\\.") ділить дату на масив з 3 рядків
                int birthYear = Integer.parseInt(parts[2]); // беремо третій елемент (рік народження) і перетворюємо його в число,
                if (birthYear > rik) {                      // перевіряємо, чи він більший за введений користувачем рік
                    System.out.println(s);
                    kilkist++;
                }

            } catch (Exception e) {     // якщо виникла помилка
                System.out.println("! Некоректна дата у студента: " + s.getZnachennyaImya());
            }
        }
        if (kilkist == 0) {
            System.out.println("\n! Немає студентів народжених після " + rik);
        }
        else {
            System.out.println("\nКількість студентів народжених після вказаного року: " + kilkist);
        }
    }

    // метод для виведення студентів вказаної групи
    public static void pokazatyZaGrupa(List<Student> students, String grupa) {
        System.out.println("\n--- Студенти групи '" + grupa + "' ---");
        int kilkist = 0;
        for (Student s : students) {
            if (s.getZnachennyaGrupa().equalsIgnoreCase(grupa)) {   // ігноруємо регістр
                System.out.println(s);
                kilkist++;
            }
        }
        if (kilkist == 0) {
            System.out.println("\n! Немає студентів групи " + grupa);
        }
        else {
            System.out.println("\nКількість студентів групи: " + kilkist);
        }
    }

    // метод для зчитування даних з файлу
    public static List<Student> chytaemoZFile(String fileName) {
        List<Student> list = new ArrayList<>(); // створюється динамічний масив (можна додавати або видаляти елементи без обмеження розміру)
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {    // відкривається файл для зчитування даних
                                                                               // який автоматично закриється після роботи
                                                                                    // BufferedReader читає файл построчно
            String line;    // для збереження одного рядка з файлу
            while ((line = br.readLine()) != null) {        // цикл читає файл построчно, поки не дійде до кінця
                Student s = Student.fromFileString(line);   // перетворюється рядок з файлу на об’єкт
                if (s != null) list.add(s);                 // якщо рядок був коректний, то студент додається до списку
            }
            System.out.println("Дані зчитано з файла. Кількість студентів: " + list.size());
        } catch (IOException e) {
            System.out.println("! Не вдалося прочитати файл: " + e.getMessage());
        }
        return list;
    }

    // метод для запису студента в файл
    public static void zapysatyUFile(List<Student> students, String fileName) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {  // перезаписується файл
            for (Student s : students) {
                pw.println(s.toFileString());   // перетворюється об’єкт Student у рядок, для цього викликається метод
                                                // цей рядок записується у файл через println()
            }
        } catch (IOException e) {
            System.out.println("! Помилка запису у файл: " + e.getMessage());
        }
    }

    // метод, щоб додати студента
    public static void dodatyStudenta(Scanner sc, List<Student> students) {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());
            for (Student s : students) {
                if (s.getId() == id) {
                    System.out.println("Студент з таким ID вже існує!");
                    return;
                }
            }

            System.out.print("Прізвище: ");
            String prizvyshche = sc.nextLine();

            System.out.print("Ім'я: ");
            String imya = sc.nextLine();

            System.out.print("По батькові: ");
            String pobatkovi = sc.nextLine();

            System.out.print("Дата народження (дд.мм.рррр): ");
            String dataNarodzhennya = sc.nextLine();

            System.out.print("Адреса: ");
            String adresa = sc.nextLine();

            System.out.print("Телефон: ");
            String telefon = sc.nextLine();

            System.out.print("Факультет: ");
            String fakultet = sc.nextLine();

            System.out.print("Курс: ");
            int kurs = Integer.parseInt(sc.nextLine());

            System.out.print("Група: ");
            String grupa = sc.nextLine();

            // ств. новий об'єкт
            students.add(new Student(id, prizvyshche, imya, pobatkovi,
                    dataNarodzhennya, adresa, telefon, fakultet, kurs, grupa));
            System.out.println("Студента додано!");
        } catch (Exception e) {
            System.out.println("! Помилка введення: " + e.getMessage());
        }
    }

    //  метод для видалення студента за ID
    public static void vidalytyStudenta(List<Student> students, Scanner sc) {
        System.out.print("Введіть ID студента для видалення: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            boolean znaydeno = false;
            Iterator<Student> it = students.iterator(); // спеціальний об’єкт для поступового проходження списку students
            while (it.hasNext()) {  // поки є наступний студент у списку
                Student s = it.next();  // беремо наступного студента
                if (s.getId() == id) {
                    it.remove();    // якщо id співпадають - видаляємо цей об'єкт
                    znaydeno = true;
                    System.out.println("Студента з ID " + id + " видалено.");
                    break;
                }
            }
            if (!znaydeno) {
                System.out.println("Студента з ID " + id + " не знайдено.");
            }
        } catch (NumberFormatException e) {
            System.out.println("! Некоректне введення ID. Введіть число.");
        } catch (Exception e) {
            System.out.println("! Помилка при видаленні студента: " + e.getMessage());
        }
    }

    // метод для виведення всіх студентів
    public static void pokazatyVsih(List<Student> students) {
        System.out.println("\n--- Список усіх студентів ---");
        int kilkist = 0;

        if (students.isEmpty()) { // якщо список порожній
            System.out.println("Список порожній. Дані відсутні.");
            return;
        }

        for (Student s : students) { // перебираємо кожного студента
            System.out.println(s);   // використовуємо перевизначений toString()
            kilkist++;
        }

        if (kilkist == 0) {
            System.out.println("\n! Студенти відсутні ");
        }
        else {
            System.out.println("\nКількість студентів: " + kilkist);
        }
    }


    // ===== меню =====
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);    // створюється об’єкт Scanner для зчитування введення з клавіатури
                                                // через sc можна отримувати дані
        List<Student> students = new ArrayList<>();
        boolean aktyvne = true;

        while (aktyvne) {
            System.out.println("\n===== МЕНЮ =====");
            System.out.println("1. Зчитати дані з файла");
            System.out.println("2. Додати нового студента");
            System.out.println("3. Показати всіх студентів"); // новий пункт меню
            System.out.println("4. Показати студентів заданого факультету");
            System.out.println("5. Показати студентів, народжених після року");
            System.out.println("6. Показати студентів певної групи");
            System.out.println("7. Зберегти дані у файл");
            System.out.println("8. Видалити студента за ID");
            System.out.println("0. Вийти");
            System.out.print("> Ваш вибір: ");

            String vybir = sc.nextLine();
            switch (vybir) {
                case "1":
                    students = chytaemoZFile(FILE_NAME);
                    break;
                case "2":
                    dodatyStudenta(sc, students);
                    break;
                case "3": // новий пункт
                    pokazatyVsih(students); // виклик функції для показу всіх студентів
                    break;
                case "4":
                    System.out.print("Введіть факультет: ");
                    pokazatyZaFakultet(students, sc.nextLine());
                    break;
                case "5":
                    System.out.print("Введіть рік: ");
                    int rik = Integer.parseInt(sc.nextLine());
                    pokazatyPisljaRoku(students, rik);
                    break;
                case "6":
                    System.out.print("Введіть групу: ");
                    pokazatyZaGrupa(students, sc.nextLine());
                    break;
                case "7":
                    zapysatyUFile(students, FILE_NAME);
                    System.out.println("Дані збережено у файл.");
                    break;
                case "8":
                    vidalytyStudenta(students, sc);
                    break;
                case "0":
                    aktyvne = false;
                    break;
                default:
                    System.out.println("! Невідомий пункт меню. Спробуйте ще раз.");
            }
        }

        System.out.println("Програму завершено.");
    }
}
