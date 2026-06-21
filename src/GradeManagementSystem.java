
import java.util.ArrayList;
import java.util.Scanner;

public class GradeManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<StudentGrade> students = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== GRADE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Generate Report");
            System.out.println("5. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    ReportGenerator.generateReport(students);
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    static void addStudent() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        double[] marks = new double[5];

        for (int i = 0; i < 5; i++) {

            do {
                System.out.print("Enter Subject " + (i + 1) + " Marks: ");
                marks[i] = sc.nextDouble();

            } while (marks[i] < 0 || marks[i] > 100);
        }

        sc.nextLine();

        students.add(new StudentGrade(name, marks));

        System.out.println("Student Added Successfully!");
    }

    static void viewStudents() {

        for (StudentGrade student : students) {
            student.displayStudent();
        }
    }

    static void searchStudent() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        for (StudentGrade student : students) {

            if (student.getName().equalsIgnoreCase(name)) {
                student.displayStudent();
                return;
            }
        }

        System.out.println("Student Not Found!");
    }
}
