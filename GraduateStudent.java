public class GraduateStudent extends Student {

    public GraduateStudent() {
        super();
    }

    public GraduateStudent(String name) {
        super(name);
    }

    @Override
    public String computeCourseGrade() {
        int total = 0;

        for (int score : test) {
            total += score;
        }

        int average = total / NUM_OF_TESTS;

        if (average >= 80) {
            courseGrade = "Pass";
        } else {
            courseGrade = "Fail";
        }

        return courseGrade;
    }
}