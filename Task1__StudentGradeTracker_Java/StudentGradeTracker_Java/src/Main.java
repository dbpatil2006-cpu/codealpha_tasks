/*
    * Student Grade Tracker
    * Internship Project - CodeAlpha
    * Developed by Dhiraj Patil
    */

import java.util.*;
import java.io.*;

public class Main { 

    static void greeting() {
        System.out.println("Welcome to Student Grade Tracker!");
    }

    static double calculateAverage(double totalMarks , int n) {
        return totalMarks / n ;
    }

    static void displayStudents(Student[] students, int studentCount) {

        System.out.println("\n----------- STUDENT LIST -----------");

        System.out.println("No.  Name                 Marks    Grade");
        System.out.println("-------------------------------------------");
        printSeparator();
        
        if (studentCount == 0) {
            System.out.println("No students added yet.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {

            System.out.printf(
                "%-4d %-20s %-8.2f %s%n",
                i + 1,
                students[i].getName(),
                students[i].getMarks(),
                students[i].getGrade()
            );
        }
    }

    static void showStatistics(Student[] students, int studentCount) {

        if (studentCount == 0 ) {
            System.out.println("No students available.");
            return;
        }

        double totalMarks = 0;
        double highestMarks = students[0].getMarks();
        double lowestMarks = students[0].getMarks();

        for (int i = 0; i < studentCount; i++) {

            totalMarks = totalMarks + students[i].getMarks();

            if (students[i].getMarks() > highestMarks) {
                highestMarks = students[i].getMarks();
            }

            if (students[i].getMarks() < lowestMarks) {
                lowestMarks = students[i].getMarks();
            }
        }

        double average = totalMarks / studentCount;

        System.out.println("\n----------- STATISTICS -----------");
        printSeparator();

        System.out.println("Total Students : " + studentCount);
        System.out.printf("Average of Marks : %.2f%n" , average);
        System.out.printf("Highest Marks : %.2f%n" ,highestMarks);
        System.out.printf("Lowest Marks : %.2f%n" , lowestMarks);
        System.out.println("----------------------------------");
        }

    static int addStudent(Student[] students, int studentCount, Scanner sc) {

        if (studentCount >= students.length) {
            System.out.println("Student limit reached. Cannot add more students.");
            return studentCount;
        }
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        double getMarks;

        while (true) {

            System.out.print("Enter marks (0-100): ");

            if (sc.hasNextDouble()) {

                getMarks = sc.nextDouble();

                if (getMarks >= 0 && getMarks <= 100) {
                    break;
                }
                

                System.out.println("Invalid marks! Please enter between 0 and 100.");

            } else {
                
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
            }
        }

            students[studentCount] = new Student(name, getMarks);

            studentCount++;
            saveStudents(students, studentCount);

            System.out.println("\nStudent added successfully!");
            System.out.println("Student: " + students[studentCount - 1]);

            return studentCount;
        }

    static void searchStudent(Student[] students, int studentCount, Scanner sc) {

        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        sc.nextLine();

        System.out.print("Enter student name to search: ");
        String searchName = sc.nextLine();

        boolean found = false;

        System.out.println("\n----------- SEARCH RESULTS -----------");

        for (int i = 0; i < studentCount; i++) {

            if (students[i].getName().toLowerCase().contains(searchName.toLowerCase())) {
                
                System.out.printf(
                "%-4d %-20s %-8.2f %s%n",
                i + 1,
                students[i].getName(),
                students[i].getMarks(),
                students[i].getGrade()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found matching: " + searchName);
        }

        printSeparator();
    }

    static void updateStudentMarks(Student[] students, int studentCount, Scanner sc) {

        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        sc.nextLine();

        System.out.print("Enter student name: ");
        String searchName = sc.nextLine();

        for (int i = 0 ; i < studentCount; i++) {

            if (students[i].getName().equalsIgnoreCase(searchName)) {

                double newMarks;

                while (true) {
                    
                    System.out.print("Enter new marks (0-100): ");

                    if(sc.hasNextDouble()) {

                        newMarks =sc.nextDouble();

                        if (newMarks >= 0 && newMarks <= 100) {
                            break;
                        }

                        System.out.println(
                            "Invalid marks! Please enter between 0 and 100."
                        );
                    }else {
                        
                        System.out.println(
                            "Invalid input! Please enter a number."
                        );

                        sc.next();
                    }
                }

                students[i].setMarks(newMarks);

                saveStudents(students, studentCount);

                System.out.println("\nStudent marks updated successfully!");
                System.out.println("Updated Student: " + students[i]);

                return;

            }
        }

        System.out.println("Student not found.");
    }

    static int deleteStudent(Student[] students, int studentCount, Scanner sc) {

        if (studentCount == 0) {
            System.out.println("No student avialable.");
            return studentCount;
        }

        sc.nextLine();

        System.out.print("Enter student name to delete: ");
        String searchName = sc.nextLine();

        for (int i = 0; i < studentCount; i++) {

            String deleteName = students[i].getName();

            if (students[i].getName().equalsIgnoreCase(searchName)) {

                for (int j = i; j < studentCount - 1; j++) {
                    students[j] = students[j +1];
                }

                students[studentCount - 1] = null;
                studentCount--;
                saveStudents(students, studentCount);

                System.out.println("\nStudnet '" + deleteName + "' delete successfully!");

                return studentCount;
            }
        }

        System.out.println("Student not found.");

        return studentCount;
    }

    static void showMenu() {

            showTitle();

            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Show Statistics");
            System.out.println("4. Search Student");
            System.out.println("5. Update Student Marks");
            System.out.println("6. Delete Student");
            System.out.println("7. Sort Students");
            System.out.println("8. Exit");

    }

    static void showTitle() {
        System.out.println("\n========================================");
        System.out.println("       STUDENT GRADE TRACKER");
        System.out.println("\n========================================");
    }

    static void printSeparator() {
        System.out.println("----------------------------------------");
    }


    static void swapStudents(Student[] students, int first, int second) {

        Student temp = students[first];
        students[first] = students[second];
        students[second] = temp;
    }

    static void sortStudents(Student[] students, int studentCount, int sortChoice) {

        for (int i = 0; i < studentCount - 1; i++) {

            for (int j = 0; j < studentCount - 1 - i; j++) {

                boolean shouldSwap = false;

                if (sortChoice == 1) {

                    // Marks: Highest to Lowest
                    if (students[j].getMarks() < students[j + 1].getMarks()) {
                        shouldSwap = true;
                    }

                } else if (sortChoice == 2) {

                    // Marks: Lowest to Highest
                    if (students[j].getMarks() > students[j + 1].getMarks()) {
                        shouldSwap = true;
                    }

                } else if (sortChoice == 3) {

                    // Name: A to Z
                    if (students[j].getName().compareToIgnoreCase(students[j + 1].getName()) > 0) {
                        shouldSwap = true;
                    }

                } else if (sortChoice == 4) {

                    // Name: Z to A
                    if (students[j].getName().compareToIgnoreCase(students[j + 1].getName()) < 0) {
                        shouldSwap = true;
                    }
                }else if (sortChoice == 5) {

                    // Grade: Highest to Lowest

                    if (getGradeValue(students[j].getGrade())< getGradeValue(students[j + 1].getGrade())) {
                        shouldSwap = true;
                    }
                }


                if (shouldSwap) {
                    swapStudents(students, j, j + 1);
                }
            }
        }

        if (sortChoice == 1) {
            System.out.println("Students sorted by marks (Highest to Lowest).");
        } else if (sortChoice == 2) {
            System.out.println("Students sorted by marks (Lowest to Highest).");
        } else if (sortChoice == 3) {
            System.out.println("Students sorted by name (A to Z).");
        } else if (sortChoice == 4) {
            System.out.println("Students sorted by name (Z to A).");
        }
        else if (sortChoice == 5) {
            System.out.println("Students sorted by grade (Highest to Lowest).");
        }
    }

    static int getGradeValue(String grade) {

        if (grade.equals("A")) {
            return 5;
        } else if (grade.equals("B")) {
            return 4;
        } else if (grade.equals("C")) {
            return 3;
        } else if (grade.equals("D")) {
            return 2;
        } else {
            return 1;
        }
    }

    static void saveStudents(Student[] students, int studentCount) {

        try {
            FileWriter writer = new FileWriter("students.txt");

            for (int i = 0; i < studentCount; i++) {

                writer.write(
                    students[i].getName() + "|" +
                    students[i].getMarks() + "\n"
                );
            }   

            writer.close();

            System.out.println("Student data saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving student data.");
            }
    }

    static int loadStudents(Student[] students) {

        int studentCount = 0;

        try {

            File file = new File("students.txt");

            if (!file.exists()) {
                return 0;
            }

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine() && studentCount < students.length) {

                String line = fileScanner.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                try {

                    String[] data = line.split("\\|");

                    if (data.length != 2) {
                        System.out.println("Skipping invalid student data: " + line);
                        continue;
                    }

                    String name = data[0].trim();
                    double marks = Double.parseDouble(data[1].trim());

                    if (name.isEmpty() || marks < 0 || marks > 100) {
                        System.out.println("Skipping invalid student data: " + line);
                        continue;
                    }

                    students[studentCount] = new Student(name, marks);

                    studentCount++;

                } catch (NumberFormatException e) {

                    System.out.println("Skipping invalid student data: " + line);
                }
            }

            fileScanner.close();

        } catch (IOException e) {

            System.out.println("Error loading student data.");
        }

        return studentCount;
    }




    public static void main (String[] args){

        Scanner sc = new Scanner (System.in);

        Student[] students = new Student[100];
            int studentCount = loadStudents(students);  

        while (true) {

            //MENU:

            showMenu();

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();

            // for add students
            if (choice == 1) {

               studentCount = addStudent(students, studentCount, sc);
            }
            // for to display students
            else if (choice ==2) {
                
                displayStudents(students, studentCount);
            }
            // for showing Statistics
            else if (choice == 3) {
                
                showStatistics(students, studentCount);
            }
            // for search student menu
            else if (choice == 4) {
                
                searchStudent(students, studentCount, sc);
            }
            // for exiting
            else if (choice == 5) {

                updateStudentMarks(students, studentCount, sc);
            }
            // for exiting
            else if (choice == 6) {

                studentCount = deleteStudent(students, studentCount, sc);
            }
            //for sorting descending
            else if (choice == 7) {

                if (studentCount == 0) {
                    System.out.println("No students available.");
                } else {

                    System.out.println("\n----------- SORT STUDENTS -----------");
                    System.out.println("1. Marks - Highest to Lowest");
                    System.out.println("2. Marks - Lowest to Highest");
                    System.out.println("3. Name - A to Z");
                    System.out.println("4. Name - Z to A");
                    System.out.println("5. Grade - Highest to Lowest");

                    System.out.print("Enter your choice: ");
                    int sortChoice = sc.nextInt();

                    if (sortChoice >= 1 && sortChoice <= 5) {
                        sortStudents(students, studentCount, sortChoice);
                    } else {
                        System.out.println("Invalid sorting choice!");
                    }
                }
            }
            // for exiting
            else if (choice == 8) {

                System.out.println("Exiting...");
                break;
            }

            else {
                System.out.println("Invalid choice!");
            }
        }

        saveStudents(students, studentCount);

        sc.close();
    }
}