public class Student {
    private String name;
    private double marks;

    // Constructor
    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for marks
    public double getMarks() {
        return marks;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Setter for marks
    public void setMarks(double marks) {
        this.marks = marks;
    }

    // Display student details
    public void displayStudent() {
        System.out.println("Student Name: " + name + " | Marks: " + marks);
    }
}