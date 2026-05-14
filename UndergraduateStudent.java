public class UndergraduateStudent extends Student {

    public UndergraduateStudent() {
        super();
    }

    public UndergraduateStudent(String name) {
        super(name);
    }

    @Override
    public String computeCourseGrade() {
        int total = 0;

        for (int score : test) {
            total += score;
        }

        int average = total / NUM_OF_TESTS;

        if (average >= 70) {
            courseGrade = "Pass";
        } else {
            courseGrade = "Fail";
        }

        return courseGrade;
    }
}