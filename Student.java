public abstract class Student implements Cloneable {
    public static final int NUM_OF_TESTS = 3;

    protected String name;
    protected int[] test;
    protected String courseGrade;

    public Student() {
        test = new int[NUM_OF_TESTS];
        courseGrade = "";
    }

    public Student(String name) {
        this.name = name;
        test = new int[NUM_OF_TESTS];
        courseGrade = "";
    }

    public String getCourseGrade() {
        return courseGrade;
    }

    public String getName() {
        return name;
    }

    public int getTestScore(int i) {
        return test[i];
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTestScore(int i, int score) {
        test[i] = score;
    }

    public abstract String computeCourseGrade();

    @Override
    public Student clone() {
        try {
            Student copy = (Student) super.clone();
            copy.test = test.clone();
            return copy;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}