//680610787 รัชชภูมิ สุทธศิลป์
public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group (A, B, AB, O)
    private String phoneNumber; // patient's phone number

    // Main constructor: all validation happens here
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;
        this.name = name;

        if (birthYear <= 2026)               // this year is 2026
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;

        if (30 <= height && height <= 300)   // Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160;               // average Thai height based on wikipedia

        if (0.5 <= weight && weight <= 500)  // Thai weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60;                // average Thai weight based on wikipedia

        // blood group must be A, B, AB or O (case-insensitive)
        if (bloodGroup != null && bloodGroup.toUpperCase().matches("A|B|AB|O"))
            this.bloodGroup = bloodGroup.toUpperCase();
        else
            this.bloodGroup = "Unknown";

        // phone number must contain only digits and dashes (at least 9 digits)
        if (phoneNumber != null && phoneNumber.matches("[0-9\\-]+")
                && phoneNumber.replace("-", "").length() >= 9)
            this.phoneNumber = phoneNumber;
        else
            this.phoneNumber = "Unknown";
    }

    // Old constructor (5 params) chains to the main constructor
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    // Default constructor chains to the 5-param constructor
    public Patient() {
        // id=999, name is Unknown, birthYear is 2026, height is 160, weight is 60
        this(999, "Unknown", 2026, 160, 60);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // BMI = weight (kg) / (height (m))^2, height is stored in cm so divide by 100
    public double getBMI() {
        double heightInMeter = height / 100;
        return weight / (heightInMeter * heightInMeter);
    }

    public double getAge(int currentYear) {
        if (currentYear > 2000)  // assumption is that the system is used after 2000
            return currentYear - birthYear;
        return -1;               // age -1 will be marked "high attention"
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                String.format("Patient BMI: %.2f", getBMI()) + "\n" +
                "Blood Group: " + bloodGroup + "\n" +
                "Phone Number: " + phoneNumber;
    }
}