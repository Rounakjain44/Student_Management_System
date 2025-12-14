import java.util.List;

public class DeleteStudent {

    public boolean deleteById(int id) {

        List<Student> students = DataStorage.getAllStudents();

        for (Student student : students) {
            if (student.getRollNo() == id) {
                students.remove(student);
                return true;   // delete successful
            }
        }

        return false; // student not found
    }
}
