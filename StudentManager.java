public class StudentManager {
    private static StudentManager instance;

    private StudentManager() {
    }

    public static StudentManager getInstance() {
        if (instance == null) {
            instance = new StudentManager();
        }

        return instance;
    }

    public void printStudentResult(Student student) {
        student.computeCourseGrade();

        System.out.println("Name: " + student.getName());
        System.out.println("Grade: " + student.getCourseGrade());
        System.out.println("----------------------");
    }
}