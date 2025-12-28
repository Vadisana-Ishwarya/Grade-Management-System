import java.util.Scanner;

public class GradeManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static String[] studentNames = new String[100];
    static int[][] marks = new int[100][5];
    static int studentCount = 0;

    static String[] subjects = {
        "Mathematics", "Science", "English", "History", "Computer"
    };

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== GRADE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Calculate Averages & Grades");
            System.out.println("4. Top Performer");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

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
                    calculateGrades();
                    break;
                case 4:
                    topPerformer();
                    break;
                case 5:
                    generateReport();
                    break;
                case 6:
                    System.out.println("Exiting System...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    static void addStudent() {
        System.out.print("Enter Student Name: ");
        studentNames[studentCount] = sc.nextLine();

        for (int i = 0; i < 5; i++) {
            int mark;
            do {
                System.out.print("Enter marks for " + subjects[i] + ": ");
                mark = sc.nextInt();
            } while (mark < 0 || mark > 100);

            marks[studentCount][i] = mark;
        }
        studentCount++;
        System.out.println("Student Added Successfully!");
    }

    static void viewStudents() {
        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {
            System.out.print(studentNames[i] + " -> ");
            for (int j = 0; j < 5; j++) {
                System.out.print(marks[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void calculateGrades() {
        for (int i = 0; i < studentCount; i++) {
            int sum = 0;
            for (int j = 0; j < 5; j++) {
                sum += marks[i][j];
            }
            double avg = sum / 5.0;
            System.out.println(studentNames[i] + " Average: " + avg + " Grade: " + getGrade(avg));
        }
    }

    static String getGrade(double avg) {
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }

    static void topPerformer() {
        double maxAvg = 0;
        String topStudent = "";

        for (int i = 0; i < studentCount; i++) {
            int sum = 0;
            for (int j = 0; j < 5; j++) sum += marks[i][j];
            double avg = sum / 5.0;

            if (avg > maxAvg) {
                maxAvg = avg;
                topStudent = studentNames[i];
            }
        }
        System.out.println("Top Performer: " + topStudent + " (" + maxAvg + ")");
    }

    static void generateReport() {
        System.out.println("\n--- PERFORMANCE REPORT ---");
        System.out.println("Total Students: " + studentCount);
        calculateGrades();
    }
}
