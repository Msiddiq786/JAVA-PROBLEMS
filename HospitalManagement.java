
class Person {
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter and Setter 
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// (Inheritance)
class Patient extends Person {
    private String disease;

    public Patient(String name, int age, String disease) {
        super(name, age); // Call base class constructor
        this.disease = disease;
    }

    // Overriding method (Polymorphism)

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Disease: " + disease);
    }
}

// Derived class for Doctor (Inheritance)
class Doctor extends Person {
    private String specialization;

    public Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }

    //  (Polymorphism)

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Specialization: " + specialization);
    }
}

// Main class
public class HospitalManagement {
    public static void main(String[] args) {
        // Creating objects
        Patient patient1 = new Patient("John Doe", 30, "Flu");
        Doctor doctor1 = new Doctor("Dr. Smith", 45, "General Physician");

        // Displaying info
        System.out.println("Patient Details:");
        patient1.displayInfo();

        System.out.println("\nDoctor Details:");
        doctor1.displayInfo();
    }
}
