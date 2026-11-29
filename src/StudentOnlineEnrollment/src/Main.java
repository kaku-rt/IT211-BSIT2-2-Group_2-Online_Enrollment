
public class Main {

    public static void main(String[] args) {

        try {
            // Create the enrollment system
            EnrollmentSystem enrollmentSystem = new EnrollmentSystem();

            // Start the application
            enrollmentSystem.start();

        } catch (Exception e) {
            System.out.println("\nAn unexpected error occurred.");
            System.out.println("Error: " + e.getMessage());

            e.printStackTrace();

        } finally {
            System.out.println("\nStudent Online Enrollment System closed.");
        }
    }
}
