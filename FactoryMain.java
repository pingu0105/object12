public class FactoryMain {
    public static void main(String[] args) {
        Student[] students = new Student[4];

        students[0] = StudentFactory.createStudent("undergraduate", "Bat");
        students[1] = StudentFactory.createStudent("undergraduate", "Dorj");
        students[2] = StudentFactory.createStudent("graduate", "Bold");
        students[3] = StudentFactory.createStudent("graduate", "Saraa");

        students[0].setTestScore(0, 70);
        students[0].setTestScore(1, 75);
        students[0].setTestScore(2, 80);

        students[1].setTestScore(0, 60);
        students[1].setTestScore(1, 65);
        students[1].setTestScore(2, 70);

        students[2].setTestScore(0, 85);
        students[2].setTestScore(1, 90);
        students[2].setTestScore(2, 95);

        students[3].setTestScore(0, 75);
        students[3].setTestScore(1, 78);
        students[3].setTestScore(2, 80);

        for (Student student : students) {
            student.computeCourseGrade();

            System.out.println("Name: " + student.getName());
            System.out.println("Grade: " + student.getCourseGrade());
            System.out.println("----------------------");
        }
    }
}