
import java.time.LocalDate;

public class Enrollment {

    private String enrollmentId;
    private String status;
    private LocalDate enrollmentDate;

    public Enrollment() {
        status = "Not Enrolled";
    }

    public String getEnrollmentId() {
        return enrollmentId;
    }

    public String getStatus() {
        return status;
    }

    public boolean validateEnrollment(Student student) {

        if (!student.getRequirements().isComplete()) {
            status = "Incomplete Requirements";
            return false;
        }

        if (!student.getRequirements().isVerified()) {
            status = "Requirements Not Verified";
            return false;
        }

        if (student.getSelectedBlock() == null) {
            status = "Block Not Selected";
            return false;
        }

        if (!student.getSubjectSelection().validateSelection()) {
            status = "Invalid Subject Selection";
            return false;
        }

        if ("Irregular".equalsIgnoreCase(
                student.getClassification())
                && !student.isAdviserApproved()) {

            status = "Waiting for Adviser Approval";
            return false;
        }

        status = "Ready for Enrollment";
        return true;
    }

    public boolean confirmEnrollment(Student student) {

        if (!validateEnrollment(student)) {
            System.out.println("Enrollment failed: " + status);
            return false;
        }

        if (!student.getSelectedBlock().addStudent(
                student.getStudentId())) {
            status = "Block Full";
            return false;
        }

        for (Subject subject :
                student.getSubjectSelection().getSelectedSubjects()) {

            if (!subject.reserveSlot(student.getStudentId())) {
                for (Subject previous :
                        student.getSubjectSelection().getSelectedSubjects()) {
                    previous.releaseSlot(student.getStudentId());
                }

                student.getSelectedBlock().removeStudent(
                        student.getStudentId());

                status = "Subject Slot Unavailable";
                return false;
            }
        }

        enrollmentId = "ENR-" + student.getStudentId();
        enrollmentDate = LocalDate.now();
        status = "Successfully Enrolled";

        generateConfirmation(student);
        return true;
    }

    public void generateConfirmation(Student student) {

        System.out.println("\n==================================");
        System.out.println("     ENROLLMENT CONFIRMATION");
        System.out.println("==================================");

        System.out.println("Enrollment ID: " + enrollmentId);
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getName());
        System.out.println("Year Level: " + student.getYearLevel());
        System.out.println("Classification: " + student.getClassification());
        System.out.println("Block: " + student.getSelectedBlock().getBlockId());
        System.out.println("Date: " + enrollmentDate);

        student.getSubjectSelection().displaySelectedSubjects();

        System.out.println("Status: " + status);
        System.out.println("==================================");
    }

    public void displayStatus() {
        System.out.println("Enrollment ID: " + enrollmentId);
        System.out.println("Status: " + status);
    }
}
