import java.util.ArrayList;
public class DataStorage {

    private static ArrayList<Student> students = new ArrayList<>();

    public static void addStudent(Student student) {
        students.add(student);
    }

    public static ArrayList<Student> getAllStudents() {
        return students;
    }
}
