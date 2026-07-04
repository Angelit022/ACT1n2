public class Student {

    // Fields
    private String name;
    private int grade1;
    private int grade2;
    private int grade3;

    // Constructor
    public Student(String name, int grade1, int grade2, int grade3) {
        this.name = name;
        this.grade1 = grade1;
        this.grade2 = grade2;
        this.grade3 = grade3;
    }

    // Method to calculate average
    public double calculateAverage() {
        return (grade1 + grade2 + grade3) / 3.0;
    }

    // Method to display information
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.printf("Average Grade: %.2f%n", calculateAverage());
    }
}