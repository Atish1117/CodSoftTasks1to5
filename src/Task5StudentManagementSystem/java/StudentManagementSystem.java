package Task5StudentManagementSystem.java;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class StudentManagementSystem {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private static final String FILE_NAME = "students.txt";

    public StudentManagementSystem() {
        loadFromFile();
    }

    private void saveToFile() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
            for (Student s : students) {
                writer.write(s.toString());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    int roll = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String grade = parts[2].trim();
                    students.add(new Student(roll, name, grade));
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    public void addStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                System.out.println("Student with Roll No " + roll + " already exists");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty");
            return;
        }

        System.out.print("Enter Grade (A/B/C/D/F): ");
        String grade = sc.nextLine().trim().toUpperCase();
        if (!grade.matches("[ABCDF]")) {
            System.out.println("Invalid grade ");
            return;
        }

        students.add(new Student(roll, name, grade));
        saveToFile();
        System.out.println("Student added successfully");
    }

    public void removeStudent() {
        System.out.print("Enter Roll Number to remove: ");
        int roll = sc.nextInt();

        Student found = null;
        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                found = s;
                break;
            }
        }

        if (found != null) {
            students.remove(found);
            saveToFile();
            System.out.println("Student removed successfully");
        } else {
            System.out.println("Student with Roll No " + roll + " not found");
        }
    }

    public void searchStudent() {
        System.out.print("Enter Roll Number to search: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                System.out.println("\nStudent Found:");
                s.display();
                return;
            }
        }
        System.out.println("Student with Roll No " + roll + " not found");
    }

    public void editStudent() {
        System.out.print("Enter Roll Number to edit: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                System.out.print("Enter new Name (current: " + s.getName() + "): ");
                String name = sc.nextLine().trim();
                if (!name.isEmpty()) s.setName(name);

                System.out.print("Enter new Grade (current: " + s.getGrade() + "): ");
                String grade = sc.nextLine().trim().toUpperCase();
                if (!grade.isEmpty()) {
                    if (!grade.matches("[ABCDF]")) {
                        System.out.println("Invalid grade");
                        return;
                    }
                    s.setGrade(grade);
                }

                saveToFile();
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student with Roll No " + roll + " not found!");
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        System.out.println("\nAll Students");
        for (Student s : students) {
            s.display();
        }
    }

    public void start() {
        int choice;
        System.out.println("\nStudent Mananagement System :");

        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Edit Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> removeStudent();
                case 3 -> searchStudent();
                case 4 -> editStudent();
                case 5 -> displayAll();
                case 6 -> System.out.println("Exiting Student Management System.");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 6);
    }
}
