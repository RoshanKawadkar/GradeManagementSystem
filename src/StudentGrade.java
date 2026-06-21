
public class StudentGrade {

    private String name;
    private double[] marks;

    public StudentGrade(String name, double[] marks) {

        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public double[] getMarks() {
        return marks;
    }

    public void displayStudent() {

        System.out.println("\nStudent Name : " + name);

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + " : " + marks[i]);
        }

        double avg = GradeCalculator.calculateAverage(marks);

        System.out.println("Average : " + avg);
        System.out.println("Grade : " + GradeCalculator.getGrade(avg));
    }
}
