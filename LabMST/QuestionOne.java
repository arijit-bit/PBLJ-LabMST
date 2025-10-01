import java.util.ArrayList;
import java.util.Collections;

// Custom Exception
class EmptyStudentListException extends Exception {
    public EmptyStudentListException(String message) {
        super(message);
    }
}

class StudentList {
    private ArrayList<String> students;

    public StudentList() {
        students = new ArrayList<>();
    }

    // Add student
    public void addStudent(String name) {
        students.add(name);
    }

    // Remove student
    public void removeStudent(String name) {
        students.remove(name);
    }

    // Display students in alphabetical order
    public void displayStudents() throws EmptyStudentListException {
        if (students.isEmpty()) {
            throw new EmptyStudentListException("Student list is empty!");
        }
        Collections.sort(students);
        System.out.println("Sorted names: " + students);
    }
}

public class QuestionOne {
    public static void main(String[] args) {
        StudentList list = new StudentList();

        // Adding names
        System.out.println("Adding names: Alice, Bob, Charlie");
        list.addStudent("Alice");
        list.addStudent("Bob");
        list.addStudent("Charlie");

        try {
            list.displayStudents();
        } catch (EmptyStudentListException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Removing Bob
        System.out.println("Removing Bob...");
        list.removeStudent("Bob");

        try {
            list.displayStudents();
        } catch (EmptyStudentListException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Removing remaining names
        list.removeStudent("Alice");
        list.removeStudent("Charlie");

        System.out.println("Attempting to display empty list...");
        try {
            list.displayStudents();
        } catch (EmptyStudentListException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}