/**
 * Abstract base class representing a person in the system.
 * This class serves as the parent class for Student.
 * Demonstrates the OOP concepts of abstraction and inheritance.
 */
abstract class Person {
    // Private attributes for encapsulation
    private String name;
    private int id;

    /**
     * Constructor to initialize a Person object.
     * @param name The name of the person
     * @param id The unique ID of the person
     */
    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    /**
     * Getter method for name.
     * @return The name of the person
     */
    public String getName() {
        return name;
    }

    /**
     * Getter method for ID.
     * @return The ID of the person
     */
    public int getId() {
        return id;
    }

    /**
     * Abstract method to display details of the person.
     * Must be implemented by all subclasses.
     * This demonstrates polymorphism - each subclass will have different implementation.
     */
    public abstract void displayDetails();
}