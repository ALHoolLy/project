import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main class for the Student Management System.
 * This class provides a console-based menu interface to manage students.
 * Demonstrates polymorphism by storing different types of Person objects in a single list.
 */
public class StudentManagementSystem {
    // ArrayList to store all Person objects (Students)
    private static ArrayList<Person> records = new ArrayList<>();
    // ArrayList to store available course names
    private static ArrayList<String> availableCourses = new ArrayList<>();
    // Scanner for user input
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Main method entry point of the program.
     * Initializes sample courses and starts the menu loop.
     */
    public static void main(String[] args) {
        initializeCourses();
        showMenu();
    }

    /**
     * Initialize the list of available courses.
     * Adds at least 4 sample courses as required by the project specification.
     */
    private static void initializeCourses() {
        availableCourses.add("Computer Science (CS230)");
        availableCourses.add("Software Engineering");
        availableCourses.add("Data Structures");
        availableCourses.add("Object Oriented Programming");
        availableCourses.add("Database Management Systems");
        availableCourses.add("Web Development");
    }

    /**
     * Display the main menu and handle user choices.
     * Continues looping until user selects Exit option.
     */
    private static void showMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n========== University Management System ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Records");
            System.out.println("3. Exit");
            System.out.println("==================================================");
            System.out.print("Enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        displayAllRecords();
                        break;
                    case 3:
                        System.out.println("\nThank you for using the University Management System!");
                        running = false;
                        break;
                    default:
                        System.out.println("\nError: Invalid choice! Please enter a number between 1 and 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\nError: Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            }
        }

        scanner.close();
    }

    /**
     * Add a new student to the system.
     * Prompts for name, ID, course selection, and grade with validation.
     */
    private static void addStudent() {
        System.out.println("\n--- Add Student ---");

        // Get name
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        // Get ID with validation
        int id = getValidId();
        if (id == -1) return; // ID validation failed

        // Display available courses
        System.out.println("\nAvailable Courses:");
        for (int i = 0; i < availableCourses.size(); i++) {
            System.out.println((i + 1) + ". " + availableCourses.get(i));
        }

        // Get course selection
        String course = "";
        boolean validCourse = false;
        while (!validCourse) {
            try {
                System.out.print("Select course (enter number): ");
                int courseChoice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                if (courseChoice >= 1 && courseChoice <= availableCourses.size()) {
                    course = availableCourses.get(courseChoice - 1);
                    validCourse = true;
                } else {
                    System.out.println("Error: Invalid course selection. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine(); // Clear invalid input
            }
        }

        // Get grade with validation (0-100)
        double grade = -1;
        boolean validGrade = false;
        while (!validGrade) {
            try {
                System.out.print("Enter grade (0-100): ");
                grade = scanner.nextDouble();
                scanner.nextLine(); // Consume newline

                if (grade >= 0 && grade <= 100) {
                    validGrade = true;
                } else {
                    System.out.println("Error: Grade must be between 0 and 100. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine(); // Clear invalid input
            }
        }

        // Create and add student
        Student student = new Student(name, id, course, grade);
        records.add(student);
        System.out.println("\nStudent added successfully!");
    }

   


    /**
     * Display all records in the system.
     * Demonstrates polymorphism by calling displayDetails() on different object types.
     */
    private static void displayAllRecords() {
        System.out.println("\n--- All Records ---");

        if (records.isEmpty()) {
            System.out.println("No records found in the system.");
            return;
        }

        System.out.println("Total records: " + records.size());
        System.out.println();

        // Polymorphic behavior - displayDetails() behaves differently for each type
        for (Person person : records) {
            person.displayDetails();
        }
    }

    /**
     * Get a valid ID from user input with duplicate checking.
     * @return The validated ID, or -1 if validation fails
     */
    private static int getValidId() {
        int id = -1;
        boolean validId = false;

        while (!validId) {
            try {
                System.out.print("Enter ID: ");
                id = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                // Check for duplicate ID
                boolean isDuplicate = false;
                for (Person person : records) {
                    if (person.getId() == id) {
                        isDuplicate = true;
                        break;
                    }
                }

                if (isDuplicate) {
                    System.out.println("Error: ID already exists. Please enter a unique ID.");
                } else {
                    validId = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine(); // Clear invalid input
            }
        }

        return id;
    }
}