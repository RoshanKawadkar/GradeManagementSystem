
public class GradeCalculator {

    public static double calculateAverage(double[] marks) {

        double sum = 0;

        for (double mark : marks) {
            sum += mark;
        }

        return sum / marks.length;
    }

    public static String getGrade(double average) {

        if (average >= 90) {
            return "A"; 
        }else if (average >= 80) {
            return "B"; 
        }else if (average >= 70) {
            return "C"; 
        }else if (average >= 60) {
            return "D"; 
        }else {
            return "F";
        }
    }

    public static double getHighest(double[] marks) {

        double highest = marks[0];

        for (double mark : marks) {

            if (mark > highest) {
                highest = mark;
            }
        }

        return highest;
    }

    public static double getLowest(double[] marks) {

        double lowest = marks[0];

        for (double mark : marks) {

            if (mark < lowest) {
                lowest = mark;
            }
        }

        return lowest;
    }
}
