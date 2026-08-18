public class Student {
    // Student information
    private String name;
    private double marks;
    private String grade;

    // Creates a Student object
    public Student(String name, double marks){

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }

        this.name = name;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    // Calculates grade based on marks
    private static String calculateGrade(double marks) {
        if(marks >= 90) {
            return  "A";
        }else if(marks >= 80) {
            return "B"; 
        }else if(marks >= 70) {
            return "C";
        }else if(marks >= 60) {
            return "D";
        }else{
            return "F";
        }
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        return grade;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {
        
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    @Override
    public String toString() {
        return name + " - " + marks + " - Grade " + grade;
    }
}


