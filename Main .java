import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    String department;

    Student(int rollNo, String name, String department) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student[] students = {
            new Student(101, "Ravi", "CSE"),
            new Student(102, "Kiran", "ECE"),
            new Student(103, "Arun", "IT"),
            new Student(104, "Priya", "EEE")
        };

        System.out.print("Enter Roll Number to Search: ");
        int searchRoll = sc.nextInt();

        boolean found = false;

        for (Student s : students) {
            if (s.rollNo == searchRoll) {

                System.out.println("\nStudent Found!");
                System.out.println("Roll Number: " + s.rollNo);
                System.out.println("Name: " + s.name);
                System.out.println("Department: " + s.department);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }

        sc.close();
    }
}
