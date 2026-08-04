import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Scanner;

/* ============================================================
   CUSTOM EXCEPTIONS
   ------------------------------------------------------------
   Creating our OWN exception classes (extending Exception)
   lets us throw errors that are specific and meaningful to
   THIS program, instead of generic ones.
   ============================================================ */
class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}

class DuplicateStudentException extends Exception {
    public DuplicateStudentException(String message) {
        super(message);
    }
}

class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

/* ============================================================
   STUDENT CLASS
   ------------------------------------------------------------
   Uses a HashMap internally to store subject -> marks pairs,
   since each subject name is unique per student and we want
   fast lookup/update by subject name.
   ============================================================ */
class Student {
    private String id;
    private String name;

    // COLLECTION: HashMap<Key, Value>
    // Key = subject name (String), Value = marks (Integer)
    // A HashMap is used here because subjects act like unique
    // labels mapped to a score - fast to look up, no duplicates.
    private HashMap<String, Integer> subjectMarks;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.subjectMarks = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public HashMap<String, Integer> getSubjectMarks() {
        return subjectMarks;
    }

    // EXCEPTION HANDLING: validate marks range and throw a
    // custom exception if invalid, instead of silently
    // accepting bad data.
    public void addMarks(String subject, int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException(
                    "Marks must be between 0 and 100. Got: " + marks);
        }
        subjectMarks.put(subject, marks); // put() overwrites if subject already exists
    }

    public double getAverage() {
        if (subjectMarks.isEmpty()) {
            return 0.0;
        }
        int total = 0;
        for (int m : subjectMarks.values()) {
            total += m;
        }
        return (double) total / subjectMarks.size();
    }

    public void display() {
        System.out.println("ID: " + id + " | Name: " + name
                + " | Average: " + String.format("%.2f", getAverage()));
        if (subjectMarks.isEmpty()) {
            System.out.println("   (no marks recorded yet)");
        } else {
            for (String subject : subjectMarks.keySet()) {
                System.out.println("   " + subject + " : " + subjectMarks.get(subject));
            }
        }
    }
}

/* ============================================================
   STUDENT MANAGER
   ------------------------------------------------------------
   Holds the master collections and all operations. This class
   is where ArrayList, HashMap, and HashSet all come together.
   ============================================================ */
class StudentManager {

    // COLLECTION 1: ArrayList<Student>
    // Keeps students in insertion order, allows duplicates in
    // theory, and is easy to loop through for "list all" style
    // operations.
    private ArrayList<Student> studentList = new ArrayList<>();

    // COLLECTION 2: HashMap<String, Student>
    // Maps studentId -> Student object directly, so we can find
    // a specific student instantly (O(1)) instead of looping
    // through the whole ArrayList every time.
    private HashMap<String, Student> studentMap = new HashMap<>();

    // COLLECTION 3: HashSet<String>
    // Stores every DISTINCT subject name that has ever been
    // recorded across all students. A HashSet automatically
    // ignores duplicates, which is exactly what we want here.
    private HashSet<String> allSubjects = new HashSet<>();

    public void addStudent(String id, String name) throws DuplicateStudentException {
        if (studentMap.containsKey(id)) {
            throw new DuplicateStudentException("A student with ID " + id + " already exists.");
        }
        Student student = new Student(id, name);
        studentList.add(student);      // ArrayList
        studentMap.put(id, student);   // HashMap
        System.out.println("Student added: " + name);
    }

    public Student findStudent(String id) throws StudentNotFoundException {
        Student student = studentMap.get(id); // fast HashMap lookup
        if (student == null) {
            throw new StudentNotFoundException("No student found with ID: " + id);
        }
        return student;
    }

    public void addMarksToStudent(String id, String subject, int marks)
            throws StudentNotFoundException, InvalidMarksException {
        Student student = findStudent(id); // may throw StudentNotFoundException
        student.addMarks(subject, marks);  // may throw InvalidMarksException
        allSubjects.add(subject);          // HashSet automatically dedupes
    }

    public void removeStudent(String id) throws StudentNotFoundException {
        Student student = findStudent(id);
        studentList.remove(student);
        studentMap.remove(id);
        System.out.println("Removed student: " + student.getName());
    }

    public void displayAllStudents() {
        System.out.println("\n--- All Students (" + studentList.size() + ") ---");
        if (studentList.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }
        for (Student s : studentList) {
            s.display();
            System.out.println("-------------------------");
        }
    }

    public void displayAllSubjects() {
        System.out.println("\n--- Distinct Subjects Taught (" + allSubjects.size() + ") ---");
        if (allSubjects.isEmpty()) {
            System.out.println("No subjects recorded yet.");
            return;
        }
        for (String subject : allSubjects) {
            System.out.println("- " + subject);
        }
    }
}

/* ============================================================
   MAIN CLASS - console menu / driver code
   ============================================================ */
public class StudentManagementConsole {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice = 0;
        boolean running = true;

        while (running) {
            System.out.println("\n============================");
            System.out.println("  STUDENT MANAGEMENT MENU");
            System.out.println("============================");
            System.out.println("1. Add Student");
            System.out.println("2. Add Marks for a Student");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Remove Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Display All Distinct Subjects");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            // EXCEPTION HANDLING: nextInt() throws InputMismatchException
            // if the user types letters instead of a number. We catch it
            // so the program doesn't crash.
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume leftover newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number (1-7).");
                scanner.nextLine(); // clear the bad input from the buffer
                continue; // skip back to the top of the loop
            }

            switch (choice) {
                case 1: {
                    try {
                        System.out.print("Enter Student ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Enter Student Name: ");
                        String name = scanner.nextLine();
                        manager.addStudent(id, name);
                    } catch (DuplicateStudentException e) {
                        // EXCEPTION HANDLING: catching our own custom exception
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }

                case 2: {
                    try {
                        System.out.print("Enter Student ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Enter Subject Name: ");
                        String subject = scanner.nextLine();
                        System.out.print("Enter Marks (0-100): ");
                        int marks = scanner.nextInt();
                        scanner.nextLine();
                        manager.addMarksToStudent(id, subject, marks);
                        System.out.println("Marks added successfully.");
                    } catch (StudentNotFoundException | InvalidMarksException e) {
                        // Multi-catch: handles either exception type in one block
                        System.out.println("Error: " + e.getMessage());
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Marks must be a whole number.");
                        scanner.nextLine();
                    }
                    break;
                }

                case 3: {
                    try {
                        System.out.print("Enter Student ID to search: ");
                        String id = scanner.nextLine();
                        Student student = manager.findStudent(id);
                        System.out.println("\nStudent Found:");
                        student.display();
                    } catch (StudentNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }

                case 4: {
                    try {
                        System.out.print("Enter Student ID to remove: ");
                        String id = scanner.nextLine();
                        manager.removeStudent(id);
                    } catch (StudentNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }

                case 5:
                    manager.displayAllStudents();
                    break;

                case 6:
                    manager.displayAllSubjects();
                    break;

                case 7:
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-7.");
            }
        }

        scanner.close();
    }
}