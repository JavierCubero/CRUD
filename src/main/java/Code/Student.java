package Code;

public class Student {
    private final String expedient;
    private String name;

    public Student(String expedient, String name) {
        this.expedient = expedient;
        this.name = name;
    }

    public String getExpedient() {
        return String.valueOf(expedient);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toCSV() {
        return expedient + "," + name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "expedient=" + expedient +
                ", name='" + name + '\'' +
                '}';
    }
}
