
import java.util.ArrayList;

public class ReportGenerator {

    public static void generateReport(ArrayList<StudentGrade> students) {

        if (students.isEmpty()) {

            System.out.println("No Records Found!");
            return;
        }

        StudentGrade topStudent = students.get(0);

        for (StudentGrade student : students) {

            double avg1
                    = GradeCalculator.calculateAverage(student.getMarks());

            double avg2
                    = GradeCalculator.calculateAverage(topStudent.getMarks());

            if (avg1 > avg2) {
                topStudent = student;
            }
        }

        System.out.println("\n===== PERFORMANCE REPORT =====");

        System.out.println("Total Students : " + students.size());

        System.out.println("\nTop Performer : "
                + topStudent.getName());

        System.out.println("Average Marks : "
                + GradeCalculator.calculateAverage(
                        topStudent.getMarks()));
    }
}
