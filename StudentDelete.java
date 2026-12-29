public class StudentDelete {

    public static void delete(Student[] students, int rollNo) {
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null && students[i].rollNo == rollNo) {
                students[i] = null;
                System.out.println("Student Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }
}
