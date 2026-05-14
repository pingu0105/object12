public class StudentFactory {

    public static Student createStudent(String type, String name) {
        if (type.equalsIgnoreCase("undergraduate")) {
            return new UndergraduateStudent(name);
        } else if (type.equalsIgnoreCase("graduate")) {
            return new GraduateStudent(name);
        } else {
            return null;
        }
    }
}