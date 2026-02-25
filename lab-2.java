class Doctor {

    private String surname;
    private boolean hasLicense;
    private int numberOfPatients;

    //  Constructor without parameters
    public Doctor() {
        surname = "Unknown";
        hasLicense = false;
        numberOfPatients = 0;
    }

    //  Constructor with one parameter
    public Doctor(String surname) {
        this.surname = surname;
        this.hasLicense = true;
        this.numberOfPatients = 1;
    }

    //  Constructor with all parameters
    public Doctor(String surname, boolean hasLicense, int numberOfPatients) {
        this.surname = surname;
        this.hasLicense = hasLicense;
        this.numberOfPatients = numberOfPatients;
    }

    // Copy constructor
    public Doctor(Doctor otherDoctor) {
        this.surname = otherDoctor.surname;
        this.hasLicense = otherDoctor.hasLicense;
        this.numberOfPatients = otherDoctor.numberOfPatients;
    }

    // Getters
    public String getSurname() {
        return surname;
    }

    public boolean getHasLicense() {
        return hasLicense;
    }

    public int getNumberOfPatients() {
        return numberOfPatients;
    }

    // toConsole method
    public void toConsole() {
        System.out.println("Surname: " + surname);
        System.out.println("Has license: " + hasLicense);
        System.out.println("Number of patients: " + numberOfPatients);
        System.out.println("----------------------");
    }
}

public class Main {

    public static void main(String[] args) {

        // Object 1 - default constructor
        Doctor d1 = new Doctor();

        // Object 2 - full constructor
        Doctor d2 = new Doctor("Smith", true, 25);

        // Object 3 - one parameter constructor
        Doctor d3 = new Doctor("Brown");

        // Object 4 - copy constructor
        Doctor d4 = new Doctor(d1);

        // Print all objects
        d1.toConsole();
        d2.toConsole();
        d3.toConsole();
        d4.toConsole();
    }
}
