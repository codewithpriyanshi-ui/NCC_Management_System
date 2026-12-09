import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/**
 * Represents a daily or upcoming NCC parade routine schedule.
 */
public class Parade {
    public static final String[] STANDARD_ACTIVITIES = {
        "Physical Training",
        "Drill Practice",
        "Yoga Activities",
        "Map Reading Practice",
        "Training Theory Sessions"
    };

    private final String paradeId;
    private String date;
    private String time;
    private String location;
    private final ArrayList<String> activities;

    public Parade(String paradeId, String date, String time, String location, ArrayList<String> activities) {
        if (paradeId == null || paradeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Parade ID cannot be empty.");
        }
        this.paradeId = paradeId.trim().toUpperCase();
        this.date = Attendance.validateDate(date);
        this.time = validateTime(time);
        this.location = validateLocation(location);
        if (activities == null || activities.isEmpty()) {
            throw new IllegalArgumentException("At least one parade activity must be selected.");
        }
        this.activities = new ArrayList<>();
        for (String activity : activities) {
            if (activity != null && !activity.trim().isEmpty()) {
                this.activities.add(activity.trim());
            }
        }
        if (this.activities.isEmpty()) {
            throw new IllegalArgumentException("Parade activities cannot be blank.");
        }
    }

    private static String validateTime(String time) {
        if (time == null || time.trim().isEmpty()) {
            throw new IllegalArgumentException("Parade time cannot be empty.");
        }
        try {
            return LocalTime.parse(time.trim()).toString();
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid time '" + time + "'. Use 24-hour HH:MM format (e.g., 06:30).");
        }
    }

    private static String validateLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Parade location cannot be empty.");
        }
        return location.trim();
    }

    public String getParadeId() {
        return paradeId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = Attendance.validateDate(date);
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = validateTime(time);
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = validateLocation(location);
    }

    public ArrayList<String> getActivities() {
        return new ArrayList<>(activities);
    }

    @Override
    public String toString() {
        return String.format(
            "ID: %-8s | Date: %-10s | Time: %-5s | Location: %-22s | Activities: %s",
            paradeId, date, time, location, String.join(", ", activities)
        );
    }
}
