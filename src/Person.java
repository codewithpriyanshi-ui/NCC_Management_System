/**
 * Abstract base class representing a person in the NCC system.
 * Demonstrates Basic Abstraction, Encapsulation, and Inheritance (Person -> Cadet).
 */
public abstract class Person {
    private String name;
    private String phone;

    public Person(String name) {
        this(name, "N/A");
    }

    public Person(String name, String phone) {
        this.name = validateName(name);
        this.phone = validatePhone(phone);
    }

    private static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        return name.trim();
    }

    private static String validatePhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return "N/A";
        }
        String cleaned = phone.trim();
        if (!cleaned.equalsIgnoreCase("N/A") && !cleaned.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits (or leave blank for N/A).");
        }
        return cleaned.equalsIgnoreCase("N/A") ? "N/A" : cleaned;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = validateName(name);
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = validatePhone(phone);
    }

    /**
     * Returns the role of the person (overridden by subclasses).
     */
    public abstract String getRole();

    /**
     * Displays detailed information about the person (overridden by subclasses).
     */
    public abstract void displayDetails();
}
