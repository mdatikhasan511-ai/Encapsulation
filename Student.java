import java.util.ArrayList;

public class Student {
    private int student_id;
    private String student_name;
    private ArrayList<Double> grades;

    public Student(int student_id, String student_name) {
        this.student_id = student_id;
        this.student_name = student_name;
        this.grades = new ArrayList<>();
    }

    public int getStudentId() {
        return student_id;
    }

    public void setStudentId(int student_id) {
        this.student_id = student_id;
    }

    public String getStudentName() {
        return student_name;
    }

    public void setStudentName(String student_name) {
        this.student_name = student_name;
    }

    public void addGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
            System.out.println("Grade " + grade + " added successfully.");
        } else {
            System.out.println("Invalid grade. Must be between 0 and 100.");
        }
    }

    public void displayDetails() {
        System.out.println("Student ID: " + student_id);
        System.out.println("Student Name: " + student_name);
        System.out.println("Grades: " + grades);
    }

    public static void main(String[] args) {
        Student s = new Student(101, "Alice Johnson");
        s.displayDetails();

        s.addGrade(85.5);
        s.addGrade(92.0);
        s.addGrade(110.0);

        System.out.println("\nUpdated Student Details:");
        s.displayDetails();

        s.setStudentName("Bob Smith");
        s.setStudentId(102);

        System.out.println("\nAfter Updating Student Info:");
        s.displayDetails();
    }
}