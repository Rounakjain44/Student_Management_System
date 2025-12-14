import java.util.List;

public class ViewStudent {

    public void viewAllStudents() {

        List<Student> students = DataStorage.getAllStudents();

        if (students.isEmpty()) {
            System.out.println(" No students found.");
            return;
        }

        System.out.println("ID | Name | Age | Course | Marks");
        System.out.println("--------------------------------");

        for(Student student : students) {
            student.displayStudent();
        }
    }
}
