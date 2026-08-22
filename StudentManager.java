public class StudentManager {

    Student[] students = new Student[5];
    int studentCount = 0;

    public void addStudent(Student student) {
        students[studentCount] = student;
        studentCount++;
    }

    public void displayStudents() {

        for (int i = 0; i < studentCount; i++) {
            System.out.println("\nStudent #" + (i + 1));
            students[i].displayInfo();
        }
    }

    public Student findStudent(int studentId) {

        for (int i = 0; i < studentCount; i++) {
            if(students[i].getStudentId() == studentId) {
                return students[i];
            }
        }
        return null;
    }

    public void changeGrade(int studentId, double grade) {
        Student foundStudent = findStudent(studentId);

        if (foundStudent == null) {
            System.out.println("\nStudent not found.");
        } else {
            foundStudent.changeGrade(grade);
        }
    }

    public Student findTopStudent() {

        double highestGrade = students[0].getGrade();
        Student topStudent = students[0];

        for (int i = 0; i < studentCount; i++) {
            if (students[i].getGrade() > highestGrade) {
                highestGrade = students[i].getGrade();
                topStudent = students[i];
            }
        }
        return topStudent;
    }
}
