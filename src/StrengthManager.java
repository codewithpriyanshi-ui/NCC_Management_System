import java.time.LocalDate;
import java.util.HashMap;

/**
 * Computes and displays NCC Unit Strength metrics across battalions,
 * certificates, daily attendance, and camp participation.
 */
public class StrengthManager implements ManagementInterface {
    private final CadetManager cadetManager;
    private final AttendanceManager attendanceManager;
    private final CampManager campManager;

    public StrengthManager(CadetManager cadetManager, AttendanceManager attendanceManager, CampManager campManager) {
        this.cadetManager = cadetManager;
        this.attendanceManager = attendanceManager;
        this.campManager = campManager;
    }

    public int getTotalCadetStrength() {
        return cadetManager.getTotalCount();
    }

    public HashMap<String, Integer> getBattalionWiseStrength() {
        HashMap<String, Integer> map = new HashMap<>();
        for (Cadet cadet : cadetManager.getAllCadets()) {
            String bn = cadet.getBattalion();
            map.put(bn, map.getOrDefault(bn, 0) + 1);
        }
        return map;
    }

    public HashMap<String, Integer> getCertificateWiseStrength() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("A", 0);
        map.put("B", 0);
        map.put("C", 0);
        for (Cadet cadet : cadetManager.getAllCadets()) {
            String cert = cadet.getCertificate();
            map.put(cert, map.getOrDefault(cert, 0) + 1);
        }
        return map;
    }

    public void displayUnitStrengthReport(String date) {
        String validDate = Attendance.validateDate(date);
        int totalCadets = getTotalCadetStrength();
        int present = attendanceManager.getPresentCountOnDate(validDate);
        int absent = attendanceManager.getAbsentCountOnDate(validDate);
        int uniqueCampCadets = campManager.getUniqueParticipatingCadetsCount();
        int totalCampEnrollments = campManager.getTotalCampParticipations();
        HashMap<String, Integer> battalionStrength = getBattalionWiseStrength();
        HashMap<String, Integer> certStrength = getCertificateWiseStrength();

        System.out.println("============================================================");
        System.out.println("                 NCC UNIT STRENGTH REPORT                   ");
        System.out.println("============================================================");
        System.out.println("Total Cadet Strength       : " + totalCadets);
        System.out.println("Attendance Date            : " + validDate);
        System.out.println("  Present Cadets           : " + present);
        System.out.println("  Absent Cadets            : " + absent);
        System.out.println("Camp Participation         : " + uniqueCampCadets + " cadet(s) ("
                + totalCampEnrollments + " total enrollment(s))");

        System.out.println("\nBattalion-wise Strength:");
        if (battalionStrength.isEmpty()) {
            System.out.println("  No battalions registered.");
        } else {
            for (String bn : battalionStrength.keySet()) {
                System.out.printf("  %-18s : %d%n", bn, battalionStrength.get(bn));
            }
        }

        System.out.println("\nCertificate-wise Strength:");
        System.out.println("  Certificate A            : " + certStrength.get("A"));
        System.out.println("  Certificate B            : " + certStrength.get("B"));
        System.out.println("  Certificate C            : " + certStrength.get("C"));

        System.out.printf("\nOverall Unit Strength      : %d Active Cadet(s) | Avg Attendance: %.2f%%%n",
                totalCadets, attendanceManager.getAverageAttendancePercentage());
        System.out.println("============================================================");
    }

    @Override
    public String getModuleName() {
        return "NCC Strength Management";
    }

    @Override
    public void displaySummary() {
        String today = LocalDate.now().toString();
        System.out.println(
            "[" + getModuleName() + "] Total Strength: " + getTotalCadetStrength()
                + " | Present Today: " + attendanceManager.getPresentCountOnDate(today)
                + " | Absent Today: " + attendanceManager.getAbsentCountOnDate(today)
        );
    }

    @Override
    public int getTotalCount() {
        return getTotalCadetStrength();
    }
}

