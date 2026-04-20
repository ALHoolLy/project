/**
 * Student class representing a student.
 * Extends the Person class and adds student-specific attributes and methods.
 * Demonstrates inheritance and method overriding.
 */
class Student extends Person {
    // Private attributes specific to Student
    private String course;
    private double grade;

    /**
     * Constructor to initialize a Student object.
     * @param name The name of the student
     * @param id The unique ID of the student
     * @param course The course the student is enrolled in
     * @param grade The grade achieved by the student (0-100)
     */
    public Student(String name, int id, String course, double grade) {
        super(name, id); // Call parent constructor
        this.course = course;
        this.grade = grade;
    }

    /**
     * Method to check if the student has passed.
     * @return true if grade is 50 or above, false otherwise
     */
    public boolean isPass() {
        return grade >= 50;
    }

    /**
     * Overridden method to display student details.
     * Shows name, ID, course, grade, and pass/fail status.
     */
    @Override
    public void displayDetails() {
        System.out.println("===========================================");
        System.out.println("Student Information:");
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Course: " + course);
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + (isPass() ? "PASS" : "FAIL"));
        System.out.println("===========================================");
    }
}