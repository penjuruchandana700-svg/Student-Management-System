public class StudentAdd {

    public static void add(Student[] students, Student newStudent) {
        for (int i = 0; i < students.length; i++) {
            if (students[i] == null) {
                students[i] = newStudent;
                System.out.println("Student Added Successfully!");
                return;
            }
        }

        System.out.println("Student List is Full!");
    }
}
