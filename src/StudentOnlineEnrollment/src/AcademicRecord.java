
import java.util.ArrayList;
import java.util.List;

public class AcademicRecord {

    private ArrayList<Subject> completedSubjects;
    private ArrayList<Subject> failedSubjects;
    private ArrayList<String> grades;

    // Default constructor
    public AcademicRecord() {
        completedSubjects = new ArrayList<>();
        failedSubjects = new ArrayList<>();
        grades = new ArrayList<>();
    }

    // Add completed subject
    public void addCompletedSubject(Subject subject) {
        if (subject != null && !completedSubjects.contains(subject)) {
            completedSubjects.add(subject);
        }
    }

    // Add failed subject
    public void addFailedSubject(Subject subject) {
        if (subject != null && !failedSubjects.contains(subject)) {
            failedSubjects.add(subject);
        }
    }

    // Record a grade
    public void addGrade(String grade) {
        if (grade != null && !grade.trim().isEmpty()) {
            grades.add(grade);
        }
    }

    // Get completed subjects
    public ArrayList<Subject> getCompletedSubjects() {
        return completedSubjects;
    }

    // Get failed subjects
    public ArrayList<Subject> getFailedSubjects() {
        return failedSubjects;
    }

    // Get grades
    public ArrayList<String> getGrades() {
        return grades;
    }

    // Check if a subject has been completed
    public boolean hasCompletedSubject(Subject subject) {
        return completedSubjects.contains(subject);
    }

    // Check if a subject has been failed
    public boolean hasFailedSubject(Subject subject) {
        return failedSubjects.contains(subject);
    }

    // Get eligible subjects
    public ArrayList<Subject> getEligibleSubjects(
            List<Subject> availableSubjects,
            int yearLevel) {

        ArrayList<Subject> eligibleSubjects = new ArrayList<>();

        if (availableSubjects == null) {
            return eligibleSubjects;
        }

        for (Subject subject : availableSubjects) {

            if (subject == null) {
                continue;
            }

            if (!subject.getYearLevel().equals(
                    String.valueOf(yearLevel))) {
                continue;
            }

            if (completedSubjects.contains(subject)) {
                continue;
            }

            if (!subject.checkPrerequisite(this)) {
                continue;
            }

            if (subject.hasAvailableSlot()) {
                eligibleSubjects.add(subject);
            }
        }

        return eligibleSubjects;
    }

    // Set student classification
    public void checkClassification(Student student) {

        if (student == null) {
            return;
        }

        if (failedSubjects.isEmpty()) {
            student.setClassification("Regular");
        } else {
            student.setClassification("Irregular");
        }
    }

    // Display academic record
    public void displayRecord() {

        System.out.println("\n========== ACADEMIC RECORD ==========");

        System.out.println("\nCompleted Subjects:");

        if (completedSubjects.isEmpty()) {
            System.out.println("None");
        } else {
            for (Subject subject : completedSubjects) {
                System.out.println(subject.getCode()
                        + " - " + subject.getName());
            }
        }

        System.out.println("\nFailed Subjects:");

        if (failedSubjects.isEmpty()) {
            System.out.println("None");
        } else {
            for (Subject subject : failedSubjects) {
                System.out.println(subject.getCode()
                        + " - " + subject.getName());
            }
        }

        System.out.println("\nGrades:");

        if (grades.isEmpty()) {
            System.out.println("No grades recorded.");
        } else {
            for (String grade : grades) {
                System.out.println(grade);
            }
        }
    }
}
