import java.util.Scanner;


public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AddStudent addService = new AddStudent();
        ViewStudent viewService = new ViewStudent();
        SearchStudent searchService = new SearchStudent();
        DeleteStudent deleteService = new DeleteStudent();
        UpdateStudent updateService = new UpdateStudent();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // buffer clear

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    addService.addStudent(name, age, course, marks);
                    break;

                case 2:
                    viewService.viewAllStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = sc.nextInt();

                    Student student = searchService.searchById(searchId);

                    if (student != null) {
                        System.out.println("ID | Name | Age | Course | Marks");
                        System.out.println("--------------------------------");
                        student.displayStudent();
                    } else {
                        System.out.println(" Student not found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    Student existingStudent = searchService.searchById(updateId);

                    if (existingStudent == null) {
                        System.out.println("Student not found");
                        break;
                    }

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    int newAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Course: ");
                    String newCourse = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();

                    boolean updated = updateService.updateStudent(
                            updateId, newName, newAge, newCourse, newMarks
                    );

                    if (updated) {
                        System.out.println("Student updated successfully");
                    } else {
                        System.out.println("Update failed");
                    }
                    break;

                case 5:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = deleteService.deleteById(deleteId);

                    if (deleted) {
                        System.out.println("Student deleted successfully");
                    } else {
                        System.out.println(" Student not found");
                    }
                    break;

                case 6:
                    System.out.print("Exiting");

                    try {
                        for (int i = 0; i < 6; i++) {
                            Thread.sleep(500); // 500 milliseconds delay
                            System.out.print(".");
                        }
                    } catch (InterruptedException e) {
                        System.out.println("Error while exiting");
                    }

                    System.out.println("\n Thank you for using Student Management System");
                    sc.close();
                    System.exit(0);


                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
