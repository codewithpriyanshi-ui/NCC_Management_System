import java.util.ArrayList;
import java.util.HashSet;

/**
 * Represents an NCC Camp and tracks cadets registered for that camp.
 */
public class Camp {
    private final String campId;
    private String campName;
    private String campDate;
    private String location;
    private final ArrayList<String> registeredCadets;
    private final HashSet<String> registeredCadetSet;

    public Camp(String campId, String campName, String campDate, String location) {
        if (campId == null || campId.trim().isEmpty()) {
            throw new IllegalArgumentException("Camp ID cannot be empty.");
        }
        this.campId = campId.trim().toUpperCase();
        this.campName = requireNonEmpty(campName, "Camp name");
        this.campDate = Attendance.validateDate(campDate);
        this.location = requireNonEmpty(location, "Camp location");
        this.registeredCadets = new ArrayList<>();
        this.registeredCadetSet = new HashSet<>();
    }

    private static String requireNonEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    public String getCampId() {
        return campId;
    }

    public String getCampName() {
        return campName;
    }

    public void setCampName(String campName) {
        this.campName = requireNonEmpty(campName, "Camp name");
    }

    public String getCampDate() {
        return campDate;
    }

    public void setCampDate(String campDate) {
        this.campDate = Attendance.validateDate(campDate);
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = requireNonEmpty(location, "Camp location");
    }

    public void registerCadet(String regtNo) throws DuplicateCadetException {
        String normalized = Cadet.validateRegtNo(regtNo);
        if (registeredCadetSet.contains(normalized)) {
            throw new DuplicateCadetException(
                "Cadet " + normalized + " is already registered for camp " + campId + "."
            );
        }
        registeredCadetSet.add(normalized);
        registeredCadets.add(normalized);
    }

    public boolean isCadetRegistered(String regtNo) {
        if (regtNo == null) {
            return false;
        }
        return registeredCadetSet.contains(regtNo.trim().toUpperCase());
    }

    public void removeCadet(String regtNo) {
        if (regtNo == null) {
            return;
        }
        String normalized = regtNo.trim().toUpperCase();
        registeredCadetSet.remove(normalized);
        registeredCadets.remove(normalized);
    }

    public ArrayList<String> getRegisteredCadets() {
        return new ArrayList<>(registeredCadets);
    }

    public int getRegisteredCount() {
        return registeredCadets.size();
    }

    @Override
    public String toString() {
        return String.format(
            "ID: %-8s | Name: %-28s | Date: %-10s | Location: %-18s | Cadets: %d",
            campId, campName, campDate, location, registeredCadets.size()
        );
    }
}
