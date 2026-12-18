import java.util.*;

// Class name: PascalCase -> Student
class Student {
    // Variable names: camelCase
    String name;
    int rollNo;
    int[] marks = new int[5];
    int total;
    double percentage;
    String grade;

    // Method name: camelCase -> calculateTotal
    // Calculates the total marks
    void calculateTotal() {
        total = 0;
        for (int m : marks) total += m;
    }

    // Method name: camelCase -> calculatePercentage
    // Calculates the percentage
    void calculatePercentage() {
        percentage = total / 5.0;
    }

    // Method name: camelCase -> calculateGrade
    // Assigns grade based on percentage: 90=A, 75=B, 60=C, 45=D, else F
    void calculateGrade() {
        if (percentage >= 90) grade = "A";
        else if (percentage >= 75) grade = "B";
        else if (percentage >= 60) grade = "C";
        else if (percentage >= 45) grade = "D";
        else grade = "F";
    }
}

// Class name: PascalCase -> Main
public class Main {
    // Method name: camelCase -> readInt
    // Asks for a number until user enters a valid number, prevents crash on text input
    static int readInt(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            if (sc.hasNextInt()) return sc.nextInt();
            System.out.println("Enter number only!");
            sc.next(); // Discard invalid text input
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // List to store all students
        List<Student> list = new ArrayList<>();

        int n = readInt(sc, "Students count: ");
        for (int i = 0; i < n; i++) {
            Student s = new Student();
            System.out.print("Name: ");
            s.name = sc.next();

            // Rejects duplicate roll numbers
            while (true) {
                s.rollNo = readInt(sc, "RollNo: ");
                boolean dup = false;
                // Checks if this rollNo already exists in the list
                for (Student x : list) if (x.rollNo == s.rollNo) dup = true;
                if (dup) System.out.println("Duplicate! Try another.");
                else break;
            }

            // Accepts marks only between 0 and 100
            for (int j = 0; j < 5; j++) {
                while (true) {
                    int m = readInt(sc, "Mark " + (j + 1) + ": ");
                    if (m >= 0 && m <= 100) { s.marks[j] = m; break; }
                    System.out.println("Invalid! 0-100 only.");
                }
            }
            // Calculates total, percentage, grade and adds student to list
            s.calculateTotal();
            s.calculatePercentage();
            s.calculateGrade();
            list.add(s);
        }

        // Prints report and finds topper
        System.out.println("\n--- Report ---");
        Student topper = list.get(0);
        for (Student s : list) {
            System.out.println(s.name + " " + s.rollNo + " " + s.total + " " + s.percentage + " " + s.grade);
            if (s.total > topper.total) topper = s;
        }
        System.out.println("Topper: " + topper.name);

        // Searches student by roll number
        int search = readInt(sc, "Search RollNo: ");
        boolean found = false;
        for (Student s : list) {
            if (s.rollNo == search) {
                System.out.println("Found: " + s.name + " " + s.grade);
                found = true;
            }
        }
        if (!found) System.out.println("Not found");
    }
}
