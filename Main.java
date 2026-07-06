import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();
     public static void main(String[] args) {
    while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {

                int choice = sc.nextInt();
                 switch (choice) {
                    case 1:
                        addStudent();
                        break;

                    case 2:
                        viewStudents();
                        break;

                    case 3:
                        updateStudent();
                        break;

                    case 4:
                        deleteStudent();
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid numeric input.");
                sc.nextLine(); // clear invalid input

            } catch (Exception e) {

                System.out.println(e.getMessage());

            }

        }
    }

    // Add Student
    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists.");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter GPA: ");
        double gpa = sc.nextDouble();

        if (gpa < 0 || gpa > 10) {
            System.out.println("GPA must be between 0 and 10.");
            return;
        }

        students.add(new Student(id, name, gpa));

        System.out.println("Student added successfully.");
    }

    // View Students
    static void viewStudents() {

        if (students.isEmpty()) {

            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n------ Student Records ------");

        for (Student s : students) {

            System.out.println(s);
            System.out.println("-----------------------------");

        }

    }

    // Update Student
    static void updateStudent() {

        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student student = findStudent(id);

        if (student == null) {

            System.out.println("Student not found.");
            return;

        }
System.out.print("Enter New Name: ");
String name = sc.nextLine().trim();

if (name.isEmpty()) {
    System.out.println("Student name cannot be empty.");
    return;
}

if (name.equalsIgnoreCase(student.getName())) {
    System.out.println("New name cannot be the same as the current name.");
    return;
}

        System.out.print("Enter New GPA: ");
        double gpa = sc.nextDouble();

        if (gpa < 0 || gpa > 10) {

            System.out.println("GPA must be between 0 and 10.");
            return;

        }

        student.setName(name);
        student.setGpa(gpa);

        System.out.println("Student updated successfully.");
    }

    // Delete Student
    static void deleteStudent() {

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        Student student = findStudent(id);

        if (student == null) {

            System.out.println("Student not found.");
            return;

        }

        students.remove(student);

        System.out.println("Student deleted successfully.");
    }

    // Search Student
    static Student findStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {

                return s;

            }

        }

        return null;
    }

}

// Student Class
class Student {

    private int id;
    private String name;
    private double gpa;

    public Student(int id, String name, double gpa) {

        this.id = id;
        this.name = name;
        this.gpa = gpa;

    }

    public int getId() {

        return id;

    }

    public String getName() {

        return name;

    }

    public double getGpa() {

        return gpa;

    }

    public void setName(String name) {

        this.name = name;

    }

    public void setGpa(double gpa) {
     this.gpa = gpa;

    }
     @Override
    public String toString() {

        return "Student ID : " + id +
                "\nStudent Name : " + name +
                "\nGPA : " + gpa;

    }

}