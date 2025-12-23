class student{
    int id;
    String name;
    double marks;

    public student(int id,String name,double marks){
        this.id=id;
        this.name=name;
        this.marks=marks;

    }
    
    public String calculateGrade() {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 50) {
            return "C";
        } else {
            return "Fail";
        }
    }
    public void displayDetails() {
        // Calculate the grade once and store it for display
        String grade = calculateGrade();

        System.out.println("--- Student Details ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade); // Using the calculated grade
        System.out.println("-----------------------");
    }
}


