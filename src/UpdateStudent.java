import java.util.List;

public class UpdateStudent{

    public boolean updateStudent(
            int id,
            String newName,
            int newAge,
            String newCourse,
            double newMarks
    ) {

        List<Student> students = DataStorage.getAllStudents();

        for (Student student : students) {

            if (student.getRollNo() == id) {

                student.setName(newName);
                student.setAge(newAge);
                student.setCourse(newCourse);
                student.setMarks(newMarks);

                return true; // update successful
            }
        }

        return false; // student not found
    }
}
