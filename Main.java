public class Main {
    public static void main(String[] args) {

        System.out.println("======== STUDENT MANAGEMENT SYSTEM ========");

        StudentManager manager = new StudentManager();

        Student klydeStudent = new Student(100, "Klyde Garcia", "BSIT", 100.0);
        Student mariaStudent = new Student(101, "Maria Garcia", "BSIT", 90.0);
        Student jonaStudent = new Student(102, "Jona Garcia", "BSIT", 97.0);
        Student lucyStudent = new Student(103, "Lucy Garcia", "BSIT", 98.0);

        manager.addStudent(klydeStudent);
        manager.addStudent(mariaStudent);
        manager.addStudent(jonaStudent);
        manager.addStudent(lucyStudent);

        System.out.println("\n======== ALL STUDENTS ========");
        manager.displayStudents();

        System.out.println("\n======== FIND STUDENT ========");
        Student foundStudent = manager.findStudent(100);

        if (foundStudent != null) {
            foundStudent.displayInfo();
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("\n======== CHANGE GRADE ========");
        manager.changeGrade(100, 99.0);

        Student updatedStudent = manager.findStudent(100);

        if (updatedStudent != null) {
            updatedStudent.displayInfo();
        }

        System.out.println("\n======== TOP STUDENT ========");
        Student topStudent = manager.findTopStudent();

        if (topStudent != null) {
            topStudent.displayInfo();
        }

        System.out.println("\n================================");
    }
}