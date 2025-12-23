public class StudentDemo { // Renamed to follow convention and be descriptive
    public static void main(String[] args) {
        // Create 3 objects (instances) of the Student class
        
        // Student 1 (Grade A: 90+)
        student student1 = new student(101, "Alice Johnson", 92.5); // Fixed type
        
        // Student 2 (Grade B: 75-89)
        student student2 = new student(102, "Bob Smith", 78.0);   // Fixed type
        
        // Student 3 (Grade Fail: below 50)
        student student3 = new student(103, "Charlie Brown", 45.0); // Fixed type
        
        // Call the displayDetails method for each object to print details
        System.out.println("--- Printing Details for All Students ---\n");
        
        student1.displayDetails();
        
        student2.displayDetails();
        
        student3.displayDetails();
    }
}