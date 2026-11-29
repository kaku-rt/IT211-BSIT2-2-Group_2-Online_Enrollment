
import java.util.ArrayList;
import java.util.List;

public class Subject {

    private String subjectCode;
    private String subjectName;
    private String yearLevel;
    private int units;
    private int maximumStudents;
    private List<String> prerequisites;
    private List<String> enrolledStudents;
    private ClassSchedule classSchedule;

    public Subject(String subjectCode, String subjectName,
                   String yearLevel, int units,
                   ClassSchedule classSchedule) {

        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.yearLevel = yearLevel;
        this.units = units;
        this.classSchedule = classSchedule;

        maximumStudents = 50;
        prerequisites = new ArrayList<>();
        enrolledStudents = new ArrayList<>();
    }

    public String getCode() {
        return subjectCode;
    }

    public String getName() {
        return subjectName;
    }

    public String getYearLevel() {
        return yearLevel;
    }

    public int getUnits() {
        return units;
    }

    public ClassSchedule getClassSchedule() {
        return classSchedule;
    }

    public List<String> getPrerequisites() {
        return prerequisites;
    }

    public void addPrerequisite(String code) {
        if (!prerequisites.contains(code)) {
            prerequisites.add(code);
        }
    }

    public boolean checkPrerequisite(AcademicRecord record) {
        return record.checkPrerequisites(this);
    }

    public boolean hasAvailableSlot() {
        return enrolledStudents.size() < maximumStudents;
    }

    public int getAvailableSlots() {
        return maximumStudents - enrolledStudents.size();
    }

    public boolean reserveSlot(String studentId) {
        if (enrolledStudents.contains(studentId)) {
            return true;
        }

        if (!hasAvailableSlot()) {
            return false;
        }

        enrolledStudents.add(studentId);
        return true;
    }

    public void releaseSlot(String studentId) {
        enrolledStudents.remove(studentId);
    }

    public void displaySubject() {
        System.out.println("\nSubject Code: " + subjectCode);
        System.out.println("Subject Name: " + subjectName);
        System.out.println("Year Level: " + yearLevel);
        System.out.println("Units: " + units);
        System.out.println("Available Slots: " + getAvailableSlots());
        System.out.println("Schedule: " + classSchedule);
    }
}
