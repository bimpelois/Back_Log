import java.util.Scanner;

public class Grad {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        System.out.print("Enter number of subjects: ");
        int numberOfSubjects = input.nextInt();
        input.nextLine();

        double classTotal = 0;

        for (int student = 1; student <= numberOfStudents; student++) {

            System.out.print("\nEnter name of student " + student + ": ");
            String studentName = input.nextLine();

            double studentTotal = 0;

            for (int subject = 1; subject <= numberOfSubjects; subject++) {

                System.out.print("Enter score for subject " + subject + ": ");
                int score = input.nextInt();

                while (score < 0 || score > 100) {
                    System.out.println("Invalid score");
                    System.out.print("Enter a score between 0 and 100: ");
                    score = input.nextInt();
                }

                studentTotal = studentTotal + score;
            }

            input.nextLine();

            double average = studentTotal / numberOfSubjects;
            classTotal = classTotal + studentTotal;

            System.out.println("\n=========================");
            System.out.println("Student Name: " + studentName);
            System.out.println("Total Score: " + studentTotal);
            System.out.println("Average Score: " + average);
            System.out.println("=========================");
        }

        System.out.println("\n===== CLASS SUMMARY =====");
        System.out.println("Number of Students: " + numberOfStudents);
        System.out.println("Number of Subjects: " + numberOfSubjects);
        System.out.println("Class Total Score: " + classTotal);

        input.close();
    }
}
