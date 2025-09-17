import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentGrades = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Input student names and grades
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();
            studentNames.add(name);

            System.out.print("Enter grade of " + name + ": ");
            int grade = sc.nextInt();
            sc.nextLine(); // consume newline
            studentGrades.add(grade);
        }

        // Calculate average, highest, and lowest
        int sum = 0;
        int highest = studentGrades.get(0);
        int lowest = studentGrades.get(0);

        for (int grade : studentGrades) {
            sum += grade;
            if (grade > highest) highest = grade;
            if (grade < lowest) lowest = grade;
        }

        double average = (double) sum / studentGrades.size();

        // Display report
        System.out.println("\n===== Student Grades Report =====");
        for (int i = 0; i < studentNames.size(); i++) {
            String remark = getRemark(studentGrades.get(i));
            System.out.println(studentNames.get(i) + " : " + studentGrades.get(i) + " → " + remark);
        }
        System.out.println("---------------------------------");
        System.out.println("Average Score: " + average);
        System.out.println("Highest Score: " + highest);
        System.out.println("Lowest Score: " + lowest);
    }

    public static String getRemark(int grade) {
        if (grade >= 90) {
            return "Grade A (Excellent)";
        } else if (grade >= 75) {
            return "Grade B (Good)";
        } else if (grade >= 50) {
            return "Grade C (Pass)";
        } else {
            return "Fail";
        }
    }
}
