public class AddStudent {
        public void addStudent(String name, int age,  String course, double marks) {

            int id = IDGenerator.generateId();

            Student student = new Student(id, name, age, course, marks);

            DataStorage.addStudent(student);

            System.out.println("Student added successfully!");
            System.out.println("Generated Student ID: " + id);

    }

}
