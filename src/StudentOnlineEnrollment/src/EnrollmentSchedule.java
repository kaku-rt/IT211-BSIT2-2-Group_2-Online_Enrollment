
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class EnrollmentSchedule {

    private Map<String, LocalDateTime[]> schedules;

    public EnrollmentSchedule() {
        schedules = new HashMap<>();
    }

    public void setSchedule(
            String yearLevel,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime) {

        if (startDateTime == null || endDateTime == null
                || !endDateTime.isAfter(startDateTime)) {
            System.out.println("Invalid enrollment schedule.");
            return;
        }

        schedules.put(yearLevel,
                new LocalDateTime[]{
                    startDateTime,
                    endDateTime
                });

        System.out.println("Enrollment schedule saved.");
    }

    public boolean isOpen(String yearLevel) {

        LocalDateTime[] schedule = schedules.get(yearLevel);

        if (schedule == null) {
            return false;
        }

        LocalDateTime now = LocalDateTime.now();

        return !now.isBefore(schedule[0])
                && !now.isAfter(schedule[1]);
    }

    public void displaySchedule(String yearLevel) {

        LocalDateTime[] schedule = schedules.get(yearLevel);

        if (schedule == null) {
            System.out.println("No schedule available.");
            return;
        }

        System.out.println("\n===== ENROLLMENT SCHEDULE =====");
        System.out.println("Year Level: " + yearLevel);
        System.out.println("Start: " + schedule[0]);
        System.out.println("End: " + schedule[1]);
        System.out.println("Status: "
                + (isOpen(yearLevel) ? "OPEN" : "CLOSED"));
    }
}
