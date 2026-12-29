public class StudentDisplay {

    public static void display(Student[] students) {
        System.out.println("Student Details:");

        for (Student s : students) {
            if (s != null) {
                s.display();
                System.out.println("----------------");
            }
        }
    }
}
