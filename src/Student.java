public class Student {
    private  String name;
    private  int age;
    private int rollNo;  // considered it as unique key(id)
    private String course;
    private double marks;


    public Student(int rollNo, String name , int age, String course, double marks) {
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void displayStudent() {
        System.out.println(rollNo + " | " + name + " | " + age + " | " + course + " | " + marks);
    }
}
