import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Grade: ");
            int grade = sc.nextInt();
            sc.nextLine();

            students.add(new Student(name, grade));
        }

        int total = 0;
        int highest = students.get(0).getGrade();
        int lowest = students.get(0).getGrade();

        String highestStudent = students.get(0).getName();
        String lowestStudent = students.get(0).getName();

        for (Student s : students) {

            total += s.getGrade();

            if (s.getGrade() > highest) {
                highest = s.getGrade();
                highestStudent = s.getName();
            }

            if (s.getGrade() < lowest) {
                lowest = s.getGrade();
                lowestStudent = s.getName();
            }
        }

        double average = (double) total / students.size();

        System.out.println("\n========== STUDENT REPORT ==========");

        System.out.printf("%-15s %-10s\n", "Student", "Grade");

        for (Student s : students) {
            System.out.printf("%-15s %-10d\n",
                    s.getName(),
                    s.getGrade());
        }

        System.out.println("------------------------------------");
        System.out.println("Average Grade : " + average);
        System.out.println("Highest Grade : " + highest + " (" + highestStudent + ")");
        System.out.println("Lowest Grade  : " + lowest + " (" + lowestStudent + ")");

        sc.close();
    }
}