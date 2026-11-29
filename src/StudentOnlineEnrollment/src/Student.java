
public class Student {

    // Student information
    private String studentId;
    private String name;
    private int yearLevel;
    private String classification;

    // Enrollment information
    private Block selectedBlock;
    private boolean adviserApproved;

    // Student-related objects
    private AcademicRecord academicRecord;
    private EnrollmentRequirement requirements;
    private SubjectSelection subjectSelection;
    private Enrollment enrollment;

    // Default constructor
    public Student() {
        this("", "", 1);
    }

    // Main constructor
    public Student(String studentId, String name, int yearLevel) {
        this.studentId = studentId;
        this.name = name;
        this.yearLevel = yearLevel;
        this.classification = "Regular";
        this.selectedBlock = null;
        this.adviserApproved = false;

        this.academicRecord = new AcademicRecord();
        this.requirements = new EnrollmentRequirement();
        this.subjectSelection = new SubjectSelection();
        this.enrollment = new Enrollment();
    }

    // Student ID
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    // Student name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Year level
    public int getYearLevel() {
        return yearLevel;
    }

    public void setYearLevel(int yearLevel) {
        if (yearLevel >= 1 && yearLevel <= 4) {
            this.yearLevel = yearLevel;
        } else {
            System.out.println("Invalid year level. Please enter 1 to 4.");
        }
    }

    // Student classification
    public String getClassification() {
        return classification;
    }

    public void setClassification(String classification) {
        this.classification = classification;
    }

    // Selected block
    public Block getSelectedBlock() {
        return selectedBlock;
    }

    public void setSelectedBlock(Block selectedBlock) {
        this.selectedBlock = selectedBlock;
    }

    // Adviser approval
    public boolean isAdviserApproved() {
        return adviserApproved;
    }

    public void setAdviserApproved(boolean adviserApproved) {
        this.adviserApproved = adviserApproved;
    }

    // Academic record
    public AcademicRecord getAcademicRecord() {
        return academicRecord;
    }

    public void setAcademicRecord(AcademicRecord academicRecord) {
        this.academicRecord = academicRecord;
    }

    // Enrollment requirements
    public EnrollmentRequirement getRequirements() {
        return requirements;
    }

    public void setRequirements(EnrollmentRequirement requirements) {
        this.requirements = requirements;
    }

    // Subject selection
    public SubjectSelection getSubjectSelection() {
        return subjectSelection;
    }

    public void setSubjectSelection(SubjectSelection subjectSelection) {
        this.subjectSelection = subjectSelection;
    }

    // Enrollment
    public Enrollment getEnrollment() {
        return enrollment;
    }

    public void setEnrollment(Enrollment enrollment) {
        this.enrollment = enrollment;
    }

    // Display student information
    public void displayStudentInfo() {
        System.out.println("\n========== STUDENT INFORMATION ==========");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Year Level: " + yearLevel);
        System.out.println("Classification: " + classification);

        if (selectedBlock != null) {
            System.out.println("Selected Block: " + selectedBlock);
        } else {
            System.out.println("Selected Block: Not yet selected");
        }

        System.out.println("Adviser Approval: "
                + (adviserApproved ? "Approved" : "Pending"));
        System.out.println("=========================================");
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId
                + "\nName: " + name
                + "\nYear Level: " + yearLevel
                + "\nClassification: " + classification;
    }
}
