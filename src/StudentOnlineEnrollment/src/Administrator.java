
import java.time.LocalDateTime;
import java.util.List;

public class Administrator {

    private String administratorName;

    // Default constructor
    public Administrator() {
        this.administratorName = "System Administrator";
    }

    // Constructor with name
    public Administrator(String administratorName) {
        this.administratorName = administratorName;
    }

    // Get administrator name
    public String getAdministratorName() {
        return administratorName;
    }

    // Update administrator name
    public void setAdministratorName(String administratorName) {
        this.administratorName = administratorName;
    }

    // View all registered students
    public void viewStudents(List<Student> students) {

        System.out.println("\n========== REGISTERED STUDENTS ==========");

        if (students == null || students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        for (Student student : students) {
            if (student != null) {
                student.displayStudentInfo();
            }
        }

        System.out.println("Total Students: " + students.size());
    }

    // Verify student enrollment requirements
    public void verifyRequirements(Student student) {

        System.out.println("\n========== REQUIREMENTS VERIFICATION ==========");

        if (student == null) {
            System.out.println("Invalid student record.");
            return;
        }

        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getName());

        EnrollmentRequirement requirements = student.getRequirements();

        if (requirements == null) {
            System.out.println("Student requirements are not available.");
            return;
        }

        requirements.displayRequirements();

        if (requirements.isComplete()) {

            requirements.verifyAll();

            System.out.println("\nAll requirements have been verified.");

        } else {

            System.out.println("\nRequirements are incomplete.");
            System.out.println("Please submit all required documents.");
        }
    }

    // Set enrollment schedule
    public void setEnrollmentSchedule(
            EnrollmentSchedule schedule,
            String yearLevel,
            LocalDateTime startDate,
            LocalDateTime endDate) {

        if (schedule == null) {
            System.out.println("Enrollment schedule is unavailable.");
            return;
        }

        if (startDate == null || endDate == null
                || !endDate.isAfter(startDate)) {

            System.out.println("Invalid enrollment dates.");
            return;
        }

        schedule.setSchedule(yearLevel, startDate, endDate);

        System.out.println("\nEnrollment schedule successfully updated.");
        System.out.println("Year Level: " + yearLevel);
        System.out.println("Start: " + startDate);
        System.out.println("End: " + endDate);
    }

    // Display administrator information
    public void displayAdministratorInfo() {

        System.out.println("\n========== ADMINISTRATOR INFORMATION ==========");
        System.out.println("Administrator: " + administratorName);
    }
}
