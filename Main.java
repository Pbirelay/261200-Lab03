public class Main {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Example usage from the assignment
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(patient.getDetails(currentYear));
        System.out.println();

        // Test invalid patient (invalid height, weight, blood group, phone)
        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0, "Z", "abc");
        System.out.println(invalidPt.getDetails(currentYear));
        System.out.println();

        // Test old constructor (5 params)
        Patient anut = new Patient(1, "Anutin", 1966, 167, 89);
        System.out.println(anut.getDetails(currentYear));
        System.out.println();

        // Test default constructor
        Patient unknown = new Patient();
        System.out.println(unknown.getDetails(currentYear));
        System.out.println();

        // Test invalid currentYear
        System.out.println(patient.getDetails(1026));
    }
}