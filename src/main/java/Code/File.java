package Code;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class File {
    private List<Student> students;
    private Path fileCSV;

    public File(String fileCSV) {
        this.fileCSV = Paths.get(fileCSV);
        students = new ArrayList<Student>();
        chargeFromCSV();
    }
    public void insertStudent(Student student) {students.add(student);}

    public Student searchByName(String name) {
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                return student;
            }
        }
        return null;
    }

    public Student searchByExpedient(String expedient) {
        for (Student student : students) {
            if (student.getExpedient().equalsIgnoreCase(expedient)) {
                return student;
            }
        }
        return null;
    }

    public void readStudents () {
        for (Student student : students) {
            System.out.println( student );
        }
    }

    public boolean modifyStudent (String expedient, String newName) {
        Student student = searchByExpedient(expedient);
        if (student != null) {
            if (newName != null && newName.length() > 0) {
                student.setName(newName);
            }
            return true;
        }
        return false;
    }

    public boolean deleteStudent (String expedient) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getExpedient().equalsIgnoreCase(expedient)) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public void saveAsCSV () {
        List<String> lines = new ArrayList<>();
        for (Student student : students) {
            lines.add(student.toCSV());
        }
        try {
            Files.write(fileCSV, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.out.println("Error while writing to file");
        }
    }

    private void chargeFromCSV () {
        if (!Files.exists(fileCSV)) {
            return;
        }
        try {
            List<String> lines = Files.readAllLines(fileCSV);
            for (String line : lines) {
                String[] data = line.split(",");
                if (data.length == 2) {
                    Student student =  new Student(data[0],data[1]);
                    students.add(student);
                }
            }
        } catch (IOException e) {
            System.out.println("Error while reading file");;
        }
    }
}
