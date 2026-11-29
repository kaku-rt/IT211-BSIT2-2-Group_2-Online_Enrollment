
import java.util.List;

public class AcademicAdviser {

    private String adviserName;

    // Default constructor
    public AcademicAdviser() {
        this.adviserName = "Academic Adviser";
    }

    // Constructor with name
    public AcademicAdviser(String adviserName) {
        this.adviserName = adviserName;
    }

    // Get adviser name
    public String getAdviserName() {
        return adviserName;
    }

    // Update adviser name
    public void setAdviserName(String adviserName) {
        this.adviserName = adviserName;
    }

    // Review a student's subject selection
    public void reviewSubjectSelection(Student student) {

        System.out.println("\n========== SUBJECT SELECTION REVIEW ==========");

        if (student == null) {
            System.out.println("Invalid student record.");
            return;
        }

        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getName());
        System.out.println("Year Level: " + student.getYearLevel());
        System.out.println("Classification: " + student.getClassification());

        if (student.getSelectedBlock() == null) {
            System.out.println("Selected Block: None");
        } else {
            System.out.println("Selected Block: "
                    + student.getSelectedBlock());
        }

        System.out.println("Adviser Approval: "
                + (student.isAdviserApproved() ? "Approved" : "Pending"));

        System.out.println("\nReview the student's selected subjects");
        System.out.println("before approving enrollment.");
    }

    // Approve student subject selection
    public void approveSelection(Student student) {

        if (student == null) {
            System.out.println("Invalid student record.");
            return;
        }

        System.out.println("\n========== APPROVAL PROCESS ==========");

        reviewSubjectSelection(student);

        student.setAdviserApproved(true);

        System.out.println("\nStudent: " + student.getName());
        System.out.println("Subject selection has been approved.");
    }

    // Reject student subject selection
    public void rejectSelection(Student student) {

        if (student == null) {
            System.out.println("Invalid student record.");
            return;
        }

        student.setAdviserApproved(false);

        System.out.println("\n========== APPROVAL REJECTED ==========");
        System.out.println("Student: " + student.getName());
        System.out.println("Subject selection was not approved.");
    }

    // View all irregular students
    public void viewIrregularStudents(List<Student> students) {

        System.out.println("\n========== IRREGULAR STUDENTS ==========");

        if (students == null || students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        int count = 0;

        for (Student student : students) {

            if (student != null
                    && "Irregular".equalsIgnoreCase(
                            student.getClassification())) {

                count++;

                System.out.println("\nStudent ID: "
                        + student.getStudentId());

                System.out.println("Name: "
                        + student.getName());

                System.out.println("Year Level: "
                        + student.getYearLevel());

                System.out.println("Adviser Approval: "
                        + (student.isAdviserApproved()
                        ? "Approved" : "Pending"));
            }
        }

        if (count == 0) {
            System.out.println("No irregular students found.");
        } else {
            System.out.println("\nTotal Irregular Students: " + count);
        }
    }

    // Display adviser information
    public void displayAdviserInfo() {

        System.out.println("\n========== ADVISER INFORMATION ==========");
        System.out.println("Adviser: " + adviserName);
    }
}
