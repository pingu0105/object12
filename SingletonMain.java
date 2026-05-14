public class SingletonMain {
    public static void main(String[] args) {
        StudentManager manager = StudentManager.getInstance();

        Student s1 = new UndergraduateStudent("Bat");
        s1.setTestScore(0, 75);
        s1.setTestScore(1, 80);
        s1.setTestScore(2, 70);

        Student s2 = new GraduateStudent("Bold");
        s2.setTestScore(0, 85);
        s2.setTestScore(1, 90);
        s2.setTestScore(2, 88);

        manager.printStudentResult(s1);
        manager.printStudentResult(s2);
    }
}