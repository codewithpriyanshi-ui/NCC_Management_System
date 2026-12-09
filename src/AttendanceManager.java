import java.util.ArrayList;
import java.util.HashSet;

/**
 * Manages daily parade attendance records and attendance analytics.
 * Uses HashSet to prevent duplicate entries for the same cadet and parade date.
 */
public class AttendanceManager implements ManagementInterface {
    private final ArrayList<Attendance> attendanceList = new ArrayList<>();
    private final HashSet<String> attendanceKeySet = new HashSet<>();
    private final CadetManager cadetManager;

    public AttendanceManager(CadetManager cadetManager) {
        this.cadetManager = cadetManager;
    }

    private String buildKey(String regtNo, String date) {
        return regtNo + "|" + date;
    }

    public void markAttendance(String regtNo, String date, String status)
            throws CadetNotFoundException, InvalidAttendanceException {
        Cadet cadet = cadetManager.searchCadet(regtNo);
        Attendance record = new Attendance(cadet.getRegtNo(), date, status);
        String key = buildKey(record.getRegtNo(), record.getDate());

        if (attendanceKeySet.contains(key)) {
            throw new InvalidAttendanceException(
                "Duplicate attendance! Attendance for " + record.getRegtNo()
                    + " on " + record.getDate() + " is already marked."
            );
        }

        attendanceKeySet.add(key);
        attendanceList.add(record);
    }

    public void viewAttendanceHistory() {
        if (attendanceList.isEmpty()) {
            System.out.println("No attendance records found.");
            return;
        }
        System.out.println("-----------------------------------------------------------------");
        for (Attendance record : attendanceList) {
            System.out.println(record);
        }
        System.out.println("-----------------------------------------------------------------");
        System.out.println("Total Attendance Entries: " + attendanceList.size());
    }

    public void viewAttendanceByCadet(String regtNo) throws CadetNotFoundException {
        Cadet cadet = cadetManager.searchCadet(regtNo);
        boolean found = false;
        System.out.println("Attendance History for " + cadet.getName() + " (" + cadet.getRegtNo() + "):");
        for (Attendance record : attendanceList) {
            if (record.getRegtNo().equals(cadet.getRegtNo())) {
                System.out.println("  " + record);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  No parade attendance recorded yet.");
        } else {
            System.out.printf("  Attendance Percentage: %.2f%%%n", calculateAttendancePercentage(cadet.getRegtNo()));
        }
    }

    public void viewAttendanceByDate(String date) {
        String validDate = Attendance.validateDate(date);
        boolean found = false;
        System.out.println("Attendance Sheet for Date: " + validDate);
        for (Attendance record : attendanceList) {
            if (record.getDate().equals(validDate)) {
                System.out.println("  " + record);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  No attendance entries for " + validDate + ".");
        }
    }

    public int getTotalParadesForCadet(String regtNo) {
        String normalized = regtNo.trim().toUpperCase();
        int total = 0;
        for (Attendance record : attendanceList) {
            if (record.getRegtNo().equals(normalized)) {
                total++;
            }
        }
        return total;
    }

    public int getAttendedCountForCadet(String regtNo) {
        String normalized = regtNo.trim().toUpperCase();
        int present = 0;
        for (Attendance record : attendanceList) {
            if (record.getRegtNo().equals(normalized) && record.getStatus().equals("PRESENT")) {
                present++;
            }
        }
        return present;
    }

    public int getMissedCountForCadet(String regtNo) {
        return getTotalParadesForCadet(regtNo) - getAttendedCountForCadet(regtNo);
    }

    public double calculateAttendancePercentage(String regtNo) {
        int total = getTotalParadesForCadet(regtNo);
        if (total == 0) {
            return 0.0;
        }
        return (getAttendedCountForCadet(regtNo) * 100.0) / total;
    }

    public int getPresentCountOnDate(String date) {
        String validDate = Attendance.validateDate(date);
        int count = 0;
        for (Attendance record : attendanceList) {
            if (record.getDate().equals(validDate) && record.getStatus().equals("PRESENT")) {
                count++;
            }
        }
        return count;
    }

    public int getAbsentCountOnDate(String date) {
        String validDate = Attendance.validateDate(date);
        int count = 0;
        for (Attendance record : attendanceList) {
            if (record.getDate().equals(validDate) && record.getStatus().equals("ABSENT")) {
                count++;
            }
        }
        return count;
    }

    public double getAverageAttendancePercentage() {
        ArrayList<Cadet> cadets = cadetManager.getAllCadets();
        if (cadets.isEmpty() || attendanceList.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        int countedCadets = 0;
        for (Cadet cadet : cadets) {
            if (getTotalParadesForCadet(cadet.getRegtNo()) > 0) {
                sum += calculateAttendancePercentage(cadet.getRegtNo());
                countedCadets++;
            }
        }
        return countedCadets == 0 ? 0.0 : (sum / countedCadets);
    }

    public void removeAttendanceForCadet(String regtNo) {
        if (regtNo == null) {
            return;
        }
        String normalized = regtNo.trim().toUpperCase();
        for (int i = attendanceList.size() - 1; i >= 0; i--) {
            Attendance record = attendanceList.get(i);
            if (record.getRegtNo().equals(normalized)) {
                attendanceKeySet.remove(buildKey(normalized, record.getDate()));
                attendanceList.remove(i);
            }
        }
    }

    @Override
    public String getModuleName() {
        return "Attendance Management";
    }

    @Override
    public void displaySummary() {
        System.out.printf(
            "[%s] Total Records: %d | Unit Avg Attendance: %.2f%%%n",
            getModuleName(), attendanceList.size(), getAverageAttendancePercentage()
        );
    }

    @Override
    public int getTotalCount() {
        return attendanceList.size();
    }
}
