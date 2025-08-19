package OOps;

public class Details {
    // Data members
    String name;
    int rollNumber;
    float marks;

    // Constructor to initialize data
    Details(String name, int rollNumber, float marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Method to display student details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("--------------------------");
    }

    // Main method
    public static void main(String[] args) {
        // Create two student objects
        Details student1 = new Details("Alice", 101, 89.5f);
        Details student2 = new Details("Bob", 102, 93.0f);

        // Display student details
        System.out.println("Student 1 Details:");
        student1.display();

        System.out.println("Student 2 Details:");
        student2.display();
    }
}
