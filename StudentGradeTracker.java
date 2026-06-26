import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    // Student Class
    static class Student {
        int id;
        String name;
        double[] marks;

        Student(int id, String name, double[] marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        double getAverage() {
            double sum = 0;
            for (double mark : marks) {
                sum += mark;
            }
            return sum / marks.length;
        }

        double getHighestScore() {
            double highest = marks[0];
            for (double mark : marks) {
                if (mark > highest) highest = mark;
            }
            return highest;
        }

        double getLowestScore() {
            double lowest = marks[0];
            for (double mark : marks) {
                if (mark < lowest) lowest = mark;
            }
            return lowest;
        }

        // FIX 5: Added letter grade method
        String getGrade() {
            double avg = getAverage();
            if (avg >= 90) return "A+";
            else if (avg >= 80) return "A";
            else if (avg >= 70) return "B";
            else if (avg >= 60) return "C";
            else if (avg >= 50) return "D";
            else return "F";
        }

        void displayDetails() {
            System.out.println("-----------------------------------");
            System.out.println("Student ID : " + id);
            System.out.println("Name       : " + name);

            System.out.print("Marks      : ");
            for (double mark : marks) {
                System.out.print(mark + " ");
            }

            System.out.println("\nAverage    : " + String.format("%.2f", getAverage()));
            System.out.println("Highest    : " + getHighestScore());
            System.out.println("Lowest     : " + getLowestScore());
            System.out.println("Grade      : " + getGrade()); // FIX 5
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n========== Student Grade Tracker ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Summary Report");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            // FIX 4: Safe integer reading to avoid InputMismatchException
            int choice = -1;
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
            } else {
                sc.next(); // discard invalid token
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = -1;
                    if (sc.hasNextInt()) {
                        id = sc.nextInt();
                    } else {
                        sc.next();
                        System.out.println("Invalid ID! Must be a number.");
                        break;
                    }

                    // FIX 2: Duplicate ID check
                    boolean duplicate = false;
                    for (Student s : students) {
                        if (s.id == id) {
                            duplicate = true;
                            break;
                        }
                    }
                    if (duplicate) {
                        System.out.println("Student with ID " + id + " already exists!");
                        break;
                    }

                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        break;
                    }

                    double[] marks = new double[5];
                    System.out.println("Enter marks for 5 subjects (0 to 100):");

                    boolean validMarks = true;
                    for (int i = 0; i < 5; i++) {
                        System.out.print("Subject " + (i + 1) + ": ");

                        // FIX 3: Validate marks range
                        if (sc.hasNextDouble()) {
                            marks[i] = sc.nextDouble();
                            if (marks[i] < 0 || marks[i] > 100) {
                                System.out.println("Invalid mark! Must be between 0 and 100.");
                                validMarks = false;
                                sc.nextLine();
                                break;
                            }
                        } else {
                            System.out.println("Invalid input! Marks must be numbers.");
                            sc.next();
                            validMarks = false;
                            break;
                        }
                    }

                    if (validMarks) {
                        students.add(new Student(id, name, marks));
                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Student not added due to invalid marks.");
                    }
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records available.");
                    } else {
                        for (Student s : students) {
                            s.displayDetails();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    if (!sc.hasNextInt()) {
                        sc.next();
                        System.out.println("Invalid ID! Must be a number.");
                        break;
                    }
                    int searchId = sc.nextInt();
                    boolean found = false;

                    for (Student s : students) {
                        if (s.id == searchId) {
                            s.displayDetails();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No records available.");
                    } else {
                        System.out.println("\n================ Summary Report ================");
                        System.out.printf("%-5s %-15s %-10s %-10s %-10s %-6s%n",
                                "ID", "Name", "Average", "Highest", "Lowest", "Grade");
                        System.out.println("-------------------------------------------------------");

                        for (Student s : students) {
                            System.out.printf("%-5d %-15s %-10.2f %-10.2f %-10.2f %-6s%n",
                                    s.id,
                                    s.name,
                                    s.getAverage(),
                                    s.getHighestScore(),
                                    s.getLowestScore(),
                                    s.getGrade()); // FIX 5
                        }
                    }
                    break; // FIX 1: break added before default

                case 5:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    sc.close();
                    System.exit(0);

                default: // FIX 1: now properly unreachable only for truly invalid choices
                    System.out.println("Invalid choice! Please enter 1 to 5.");
                    break; // FIX 1: break added to default
            }
        }
    }
}