import java.io.*;
import java.util.*;

class Student {

    int id;
    String name;
    String department;
    int age;
    String phone;

    Student(int id, String name, String department, int age, String phone) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.age = age;
        this.phone = phone;
    }

    void display() {
        System.out.println("ID         : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Department : " + department);
        System.out.println("Age        : " + age);
        System.out.println("Phone      : " + phone);
        System.out.println("-----------------------------");
    }

    // Convert student object into a text-file record
    String toFileRecord() {
        return id + "|" + name + "|" + department + "|" + age + "|" + phone;
    }
}

public class Filehandlingtask2 {

    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "Students.txt";

    // Create file if it does not exist
    static void createFile() {
        try {
            File file = new File(FILE_NAME);

            if (file.createNewFile()) {
                System.out.println("Student file created successfully");
            } else {
                System.out.println("Student file already exists");
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    // Read all records from file
    static ArrayList<Student> readAll() {

        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 5) {
                    Student s = new Student(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        data[4]
                    );

                    students.add(s);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found. Create the file first.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading student records: " + e.getMessage());
        }

        return students;
    }

    // Save all records into file
    static void saveAll(ArrayList<Student> students) {

        try (FileWriter writer = new FileWriter(FILE_NAME)) {

            for (Student s : students) {
                writer.write(s.toFileRecord() + "\n");
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    // CREATE
    static void addStudent() {

        ArrayList<Student> students = readAll();

        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        boolean exists = students.stream()
                .anyMatch(s -> s.id == id);

        if (exists) {
            System.out.println("Student ID already exists");
            return;
        }

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter department: ");
        String department = sc.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        Student s = new Student(id, name, department, age, phone);

        // Append new student to file
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {

            writer.write(s.toFileRecord() + "\n");

            System.out.println("Student added successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    // READ
    static void displayStudents() {

        ArrayList<Student> students = readAll();

        if (students.isEmpty()) {
            System.out.println("No student records found");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // UPDATE
    static void updateStudent() {

    ArrayList<Student> students = readAll();

    System.out.print("Enter student ID to update: ");
    int id = Integer.parseInt(sc.nextLine());

    boolean found = false;

    for (Student s : students) {

        if (s.id == id) {

            found = true;

            System.out.println("Existing Student Details:");
            s.display();

            System.out.print("Enter new name: ");
            s.name = sc.nextLine();

            System.out.print("Enter new department: ");
            s.department = sc.nextLine();

            System.out.print("Enter new age: ");
            s.age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter new phone number: ");
            s.phone = sc.nextLine();

            break;
        }
    }

    if (found) {

        saveAll(students);

        System.out.println("Student details updated successfully!");

    } else {

        System.out.println("Student ID not found!");
    }
}
    // DELETE
    static void deleteStudent() {

        ArrayList<Student> students = readAll();

        System.out.print("Enter student ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        boolean removed = students.removeIf(s -> s.id == id);

        if (removed) {
            saveAll(students);
            System.out.println("Student deleted successfully");
        } else {
            System.out.println("Student not found");
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Create File");
            System.out.println("2. Add Student");
            System.out.println("3. Display Students");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    createFile();
                    break;

                case 2:
                    addStudent();
                    break;

                case 3:
                    displayStudents();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice");
                    
            }

        } while (choice != 6);
    }
}
