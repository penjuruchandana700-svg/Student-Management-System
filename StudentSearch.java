public class StudentSearch {

    public static void search(Student[] students, int rollNo) {
        boolean found = false;

        for (Student s : students) {
            if (s != null && s.rollNo == rollNo) {
                System.out.println("Student Found!");
                s.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }
}
