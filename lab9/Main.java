public class Main {
    String courseName;

    // Constructor
    public Main(String courseName) {
        this.courseName = courseName;
    }

    // Inner class
    class Student {
        String studentName;

        public Student(String studentName) {
            this.studentName = studentName;
        }

        public void showInfo() {
            System.out.println("Course: " + courseName);
            System.out.println("Student: " + studentName);
        }
    }

    // Main method
    public static void main(String[] args) {
        Main course = new Main("Java Programming");

        Main.Student student = course.new Student("shagadam");

        student.showInfo();
    }
}