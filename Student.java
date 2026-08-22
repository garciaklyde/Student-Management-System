public class Student {

    private int studentId;
    private String name;
    private String course;
    private double grade;

    public Student(int studentId, String name, String course, double grade) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.grade = grade;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public double getGrade() {
        return grade;
    }

    public void displayInfo() {
        System.out.println("\nStudent ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Grade: " + grade);
    }

    public void changeGrade(double newGrade) {

        if (newGrade < 0 || newGrade > 100) {
            System.out.println("\nInvalid grade.");
        } else {
            grade = newGrade;
        }
    }
}

