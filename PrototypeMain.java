public class PrototypeMain {
    public static void main(String[] args) {
        Student underPrototype = new UndergraduateStudent();
        Student gradPrototype = new GraduateStudent();

        Student[] students = new Student[4];

        students[0] = underPrototype.clone();
        students[0].setName("Bat");
        students[0].setTestScore(0, 75);
        students[0].setTestScore(1, 80);
        students[0].setTestScore(2, 85);

        students[1] = underPrototype.clone();


        students[2] = gradPrototype.clone();
        students[2].setName("Bold");
        students[2].setTestScore(0, 85);
        students[2].setTestScore(1, 90);
        students[2].setTestScore(2, 95);

        students[3] = gradPrototype.clone();
        students[3].setName("Saraa");
        students[3].setTestScore(0, 75);
        students[3].setTestScore(1, 80);
        students[3].setTestScore(2, 85);

        for (Student student : students) {
            student.computeCourseGrade();

            System.out.println("Name: " + student.getName());
            System.out.println("Grade: " + student.getCourseGrade());
            System.out.println("----------------------");
        }
    }
}