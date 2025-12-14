import java.util.List;

public class SearchStudent {

    public Student searchById(int id) {

        List<Student> students = DataStorage.getAllStudents();

        for (Student student : students) {
            if (student.getRollNo() == id) {
                return student;   // student mil gaya
            }
        }

        return null; // student nahi mila
    }
}

