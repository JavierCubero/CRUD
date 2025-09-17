package Code;

import java.util.Scanner;

public class MainCRUD {
    public static void main(String[] args) {
        File file = new File("students.csv");
        try (Scanner sc = new Scanner(System.in)) {
            int option = -1;

            while (option != -0) {
                System.out.println("""
                       Enter the option you want:
                       1) Show the entire file
                       2) Search in the file by expedient
                       3) Insert a new student in the file
                       4) Modify the name of a student
                       5) Delete a student in the file
                       0) Exit
                        """);

                option = sc.nextInt();
                sc.nextLine();

                switch (option) {
                    case 1:
                        file.readStudents();
                        break;
                    case 2:
                        System.out.println("Enter the student expedient: ");
                        String searchExpedient = sc.nextLine();
                        Student student = file.searchByExpedient(searchExpedient);
                        if (student != null) {
                            System.out.println(student);
                        } else  {
                            System.out.println("Student not found");
                        }
                        break;
                    case 3:
                        System.out.println("Enter the student expedient: ");
                        String expedient = sc.nextLine();
                        if (file.searchByExpedient(expedient) != null) {
                            System.out.println("Error: A student with this expedient already exists. Cannot insert duplicate");
                            break;
                        }
                        System.out.println("Enter the student name: ");
                        String name = sc.nextLine();
                        file.insertStudent(new Student(expedient, name));
                        file.saveAsCSV();
                        System.out.println("Student added successfully.");
                        break;
                    case 4:
                        System.out.println("Enter the student´s expedient you want to modify: ");
                        String expedientToModify = sc.nextLine();
                        if (file.searchByExpedient(expedientToModify) == null) {
                            System.out.println("Error: there is no student with that record");
                            break;
                        } else {
                            System.out.println("Enter the new student name: ");
                            String newName = sc.nextLine();
                            boolean modify = file.modifyStudent(expedientToModify, newName);
                            if (modify) {
                                System.out.println("Student modified successfully.");
                            } else  {
                                System.out.println("Student not modified successfully.");
                            }
                        }
                        file.saveAsCSV();
                        break;
                    case 5:
                        System.out.println("Enter the student´s expedient you want to delete: ");
                        String expedientToDelete = sc.nextLine();
                        boolean delete = file.deleteStudent(expedientToDelete);
                        if (delete) {
                            System.out.println("Student deleted successfully.");
                        } else {
                            System.out.println("The expedient has not been found to delete.");
                        }
                        file.saveAsCSV();
                        break;
                    case 0:
                    file.saveAsCSV();
                        System.out.println("File saved successfully.");
                        sc.close();
                        break;
                }
            }
        }
    }
}
