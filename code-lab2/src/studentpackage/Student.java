package studentpackage;

public class Student {
    private int id;
    private String prizvyshche;         // прізвище
    private String imya;                // ім'я
    private String pobatkovi;           // по батькові
    private String dataNarodzhennya;    // формат dd.mm.yyyy
    private String adresa;              // адреса
    private String telefon;             // телефон
    private String fakultet;            // факультет
    private int kurs;                   // курс
    private String grupa;               // група

    // конструктор, який викликається при створенні об’єкта класу й ініціалізує його поля
    public Student(int id, String prizvyshche, String imya, String pobatkovi,
                   String dataNarodzhennya, String adresa, String telefon,
                   String fakultet, int kurs, String grupa) {
        this.id = id;
        this.prizvyshche = prizvyshche;
        this.imya = imya;
        this.pobatkovi = pobatkovi;
        this.dataNarodzhennya = dataNarodzhennya;
        this.adresa = adresa;
        this.telefon = telefon;
        this.fakultet = fakultet;
        this.kurs = kurs;
        this.grupa = grupa;
    }

    // гетери
    public int getId() { return id; }
    public String getZnachennyaFakultet() { return fakultet; }
    public String getZnachennyaGrupa() { return grupa; }
    public String getZnachennyaDataNarodzhennya() { return dataNarodzhennya; }
    public String getZnachennyaImya() { return imya; }

    // сетери
    public void setPrizvyshche(String prizvyshche) { this.prizvyshche = prizvyshche; }
    public void setImya(String imya) { this.imya = imya; }
    public void setPobatkovi(String pobatkovi) { this.pobatkovi = pobatkovi; }
    public void setDataNarodzhennya(String dataNarodzhennya) { this.dataNarodzhennya = dataNarodzhennya; }
    public void setAdresa(String adresa) { this.adresa = adresa; }
    public void setTelefon(String telefon) { this.telefon = telefon; }
    public void setFakultet(String fakultet) { this.fakultet = fakultet; }
    public void setKurs(int kurs) { this.kurs = kurs; }
    public void setGrupa(String grupa) { this.grupa = grupa; }

    // перевизначений метод
    @Override
    public String toString() {
        return  "ID=" + id +
                ", " + prizvyshche +
                " " + imya +
                " " + pobatkovi +
                "; Дата народження='" + dataNarodzhennya + '\'' +
                ", Адреса='" + adresa + '\'' +
                ", Телефон='" + telefon + '\'' +
                "; Факультет='" + fakultet + '\'' +
                ", Курс=" + kurs +
                ", Група='" + grupa + "'";
    }

    // Для запису в файл
    public String toFileString() {
        return id + ";" + prizvyshche + ";" + imya + ";" + pobatkovi + ";" +
                dataNarodzhennya + ";" + adresa + ";" + telefon + ";" +
                fakultet + ";" + kurs + ";" + grupa;
    }

    // Метод перетворює рядок з файлу у готовий об’єкт
    public static Student fromFileString(String line) {
        String[] parts = line.split(";");   // розділяємо рядок через символ ;
        if (parts.length != 10) return null;
        try {
            int id = Integer.parseInt(parts[0]);
            int kurs = Integer.parseInt(parts[8]);
            return new Student(id, parts[1], parts[2], parts[3],
                    parts[4], parts[5], parts[6], parts[7], kurs, parts[9]);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
