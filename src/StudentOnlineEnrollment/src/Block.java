
import java.util.ArrayList;
import java.util.List;

public class Block {

    private String blockId;
    private String yearLevel;
    private int maximumStudents;
    private List<String> students;

    public Block(String blockId, String yearLevel) {
        this.blockId = blockId;
        this.yearLevel = yearLevel;
        maximumStudents = 50;
        students = new ArrayList<>();
    }

    public String getBlockId() {
        return blockId;
    }

    public String getYearLevel() {
        return yearLevel;
    }

    public int getStudentCount() {
        return students.size();
    }

    public int getAvailableSlots() {
        return maximumStudents - students.size();
    }

    public boolean hasAvailableSlot() {
        return students.size() < maximumStudents;
    }

    public boolean addStudent(String studentId) {
        if (students.contains(studentId)) {
            return true;
        }

        if (!hasAvailableSlot()) {
            System.out.println("Block is full.");
            return false;
        }

        students.add(studentId);
        return true;
    }

    public void removeStudent(String studentId) {
        students.remove(studentId);
    }

    public void displayBlock() {
        System.out.println("\nBlock: " + blockId);
        System.out.println("Year Level: " + yearLevel);
        System.out.println("Students: " + getStudentCount() + "/50");
        System.out.println("Available Slots: " + getAvailableSlots());
    }
}
