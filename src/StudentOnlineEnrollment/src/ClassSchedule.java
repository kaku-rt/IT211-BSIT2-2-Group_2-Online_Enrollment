
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

public class ClassSchedule {

    private String section;
    private Set<DayOfWeek> days;
    private LocalTime startTime;
    private LocalTime endTime;

    public ClassSchedule(String section, String meetingDays,
                         String startTime, String endTime) {

        this.section = section;
        this.days = new HashSet<>();
        this.startTime = LocalTime.parse(startTime);
        this.endTime = LocalTime.parse(endTime);

        if (!this.endTime.isAfter(this.startTime)) {
            throw new IllegalArgumentException("Invalid class time.");
        }

        for (String day : meetingDays.split(",")) {
            days.add(DayOfWeek.valueOf(
                    day.trim().toUpperCase()
            ));
        }
    }

    public boolean checkConflict(ClassSchedule other) {

        boolean sameDay = false;

        for (DayOfWeek day : days) {
            if (other.days.contains(day)) {
                sameDay = true;
                break;
            }
        }

        boolean overlapping =
                startTime.isBefore(other.endTime)
                && other.startTime.isBefore(endTime);

        return sameDay && overlapping;
    }

    @Override
    public String toString() {
        return section + " | " + days + " | "
                + startTime + " - " + endTime;
    }
}
