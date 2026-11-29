
import java.util.ArrayList;
import java.util.List;

public class SubjectSelection {

    private List<Subject> selectedSubjects;
    private static final int MAX_SUBJECTS = 8;

    public SubjectSelection() {
        selectedSubjects = new ArrayList<>();
    }

    public List<Subject> getSelectedSubjects() {
        return selectedSubjects;
    }

    public boolean addSubject(Subject subject,
                              AcademicRecord record) {

        if (selectedSubjects.size() >= MAX_SUBJECTS) {
            System.out.println("Maximum of 8 subjects reached.");
            return false;
        }

        if (selectedSubjects.contains(subject)) {
            System.out.println("Subject already selected.");
            return false;
        }

        if (!subject.hasAvailableSlot()) {
            System.out.println("No available slots.");
            return false;
        }

        if (!subject.checkPrerequisite(record)) {
            System.out.println("Prerequisite not completed.");
            return false;
        }

        for (Subject selected : selectedSubjects) {
            if (selected.getClassSchedule().checkConflict(
                    subject.getClassSchedule())) {

                System.out.println("Schedule conflict detected.");
                return false;
            }
        }

        selectedSubjects.add(subject);
        System.out.println("Subject added successfully.");

        return true;
    }

    public boolean dropSubject(String subjectCode) {

        for (Subject subject : selectedSubjects) {
            if (subject.getCode().equalsIgnoreCase(subjectCode)) {
                selectedSubjects.remove(subject);
                System.out.println("Subject dropped successfully.");
                return true;
            }
        }

        System.out.println("Subject not found.");
        return false;
    }

    public boolean validateSelection() {
        return !selectedSubjects.isEmpty()
                && selectedSubjects.size() <= MAX_SUBJECTS;
    }

    public void displaySelectedSubjects() {

        System.out.println("\n===== SELECTED SUBJECTS =====");

        for (Subject subject : selectedSubjects) {
            subject.displaySubject();
        }

        System.out.println("Total Subjects: "
                + selectedSubjects.size() + "/8");
    }
}
