package OOps;

public class Student  {
    // Public variable
    public String name;

    public static void main(String[] args) {
        // Create a Student object
        Student student1 = new Student();

        // Assign a value to the public variable
        student1.name = "Ranjith";

        // Print the name
        System.out.println("Student Name: " + student1.name);
    }

    public void displayDetails() {
    }
}

