import java.util.ArrayList;

/**
 * Generates comprehensive Cadet Dossier reports combining personal details,
 * parade attendance statistics, camp participation, and performance evaluation.
 */
public class DossierManager implements ManagementInterface {
    private final CadetManager cadetManager;
    private final AttendanceManager attendanceManager;
    private final CampManager campManager;

    public DossierManager(CadetManager cadetManager, AttendanceManager attendanceManager, CampManager campManager) {
        this.cadetManager = cadetManager;
        this.attendanceManager = attendanceManager;
        this.campManager = campManager;
    }

    public void displayCadetDossier(String regtNo) throws CadetNotFoundException {
        Cadet cadet = cadetManager.searchCadet(regtNo);
        int totalParades = attendanceManager.getTotalParadesForCadet(cadet.getRegtNo());
        int attended = attendanceManager.getAttendedCountForCadet(cadet.getRegtNo());
        int missed = attendanceManager.getMissedCountForCadet(cadet.getRegtNo());
        double attendancePct = attendanceManager.calculateAttendancePercentage(cadet.getRegtNo());
        ArrayList<Camp> campsAttended = campManager.getCampsAttendedByCadet(cadet.getRegtNo());

        System.out.println("============================================================");
        System.out.println("                        CADET DOSSIER                       ");
        System.out.println("============================================================");
        System.out.println("Cadet Name             : " + cadet.getName());
        System.out.println("Role                   : " + cadet.getRole());
        System.out.println("Contact Phone          : " + cadet.getPhone());
        System.out.println("Registration Number    : " + cadet.getRegtNo());
        System.out.println("Battalion              : " + cadet.getBattalion());
        System.out.println("NCC Certificate        : " + cadet.getCertificate());
        System.out.println("------------------------------------------------------------");
        System.out.println("Total Parades          : " + totalParades);
        System.out.println("Parades Attended       : " + attended);
        System.out.println("Parades Missed         : " + missed);
        System.out.printf("Attendance Percentage  : %.2f%%%n", attendancePct);
        System.out.println("------------------------------------------------------------");
        System.out.println("Camps Attended (" + campsAttended.size() + "):");
        if (campsAttended.isEmpty()) {
            System.out.println("  None recorded yet.");
        } else {
            for (Camp camp : campsAttended) {
                System.out.println("  - " + camp.getCampName() + " [" + camp.getCampId() + "] on "
                        + camp.getCampDate() + " at " + camp.getLocation());
            }
        }
        System.out.println("------------------------------------------------------------");
        System.out.println("Performance Summary    : " + evaluatePerformance(totalParades, attendancePct, campsAttended.size()));
        System.out.println("============================================================");
    }

    public String evaluatePerformance(int totalParades, double attendancePct, int campsCount) {
        if (totalParades == 0 && campsCount == 0) {
            return "Pending Evaluation (No parade or camp activity recorded yet)";
        }
        if (attendancePct >= 85.0 && campsCount >= 1) {
            return "Exemplary (High discipline, >=85% attendance, active camp participation)";
        }
        if (attendancePct >= 75.0) {
            return "Good (Meets 75% NCC parade attendance eligibility)";
        }
        if (attendancePct >= 50.0) {
            return "Satisfactory (Needs improvement to reach 75% certificate eligibility)";
        }
        return "Needs Attention (Attendance below 50%)";
    }

    @Override
    public String getModuleName() {
        return "Cadet Dossier";
    }

    @Override
    public void displaySummary() {
        System.out.println("[" + getModuleName() + "] Dossiers available for " + cadetManager.getTotalCount() + " cadet(s).");
    }

    @Override
    public int getTotalCount() {
        return cadetManager.getTotalCount();
    }
}
