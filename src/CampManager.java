import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/**
 * Manages NCC Camps and cadet camp registrations using ArrayList and HashMap.
 */
public class CampManager implements ManagementInterface {
    private final ArrayList<Camp> campList = new ArrayList<>();
    private final HashMap<String, Camp> campMap = new HashMap<>();
    private final CadetManager cadetManager;
    private int nextCampNumber = 101;

    public CampManager(CadetManager cadetManager) {
        this.cadetManager = cadetManager;
    }

    public Camp addCamp(String campName, String campDate, String location) {
        String campId = "CMP-" + nextCampNumber;
        Camp camp = new Camp(campId, campName, campDate, location);
        nextCampNumber++;
        campList.add(camp);
        campMap.put(campId, camp);
        return camp;
    }

    public Camp getCampById(String campId) {
        if (campId == null || campId.trim().isEmpty()) {
            throw new IllegalArgumentException("Camp ID cannot be empty.");
        }
        String normalized = campId.trim().toUpperCase();
        Camp camp = campMap.get(normalized);
        if (camp == null) {
            throw new IllegalArgumentException("Camp not found with ID: " + normalized);
        }
        return camp;
    }

    public void viewAllCamps() {
        if (campList.isEmpty()) {
            System.out.println("No camps scheduled yet.");
            return;
        }
        System.out.println("-----------------------------------------------------------------------------------------------");
        for (Camp camp : campList) {
            System.out.println(camp);
        }
        System.out.println("-----------------------------------------------------------------------------------------------");
        System.out.println("Total Camps: " + campList.size());
    }

    public void registerCadetForCamp(String campId, String regtNo)
            throws CadetNotFoundException, DuplicateCadetException {
        Camp camp = getCampById(campId);
        Cadet cadet = cadetManager.searchCadet(regtNo);
        camp.registerCadet(cadet.getRegtNo());
    }

    public void viewCampParticipants(String campId) {
        Camp camp = getCampById(campId);
        System.out.println("Participants for " + camp.getCampName() + " (" + camp.getCampId() + "):");
        ArrayList<String> regtNos = camp.getRegisteredCadets();
        if (regtNos.isEmpty()) {
            System.out.println("  No cadets registered for this camp yet.");
            return;
        }
        for (String regtNo : regtNos) {
            try {
                Cadet cadet = cadetManager.searchCadet(regtNo);
                System.out.println("  - " + cadet);
            } catch (CadetNotFoundException e) {
                System.out.println("  - " + regtNo);
            }
        }
    }

    public ArrayList<Camp> getCampsAttendedByCadet(String regtNo) {
        String normalized = Cadet.validateRegtNo(regtNo);
        ArrayList<Camp> attended = new ArrayList<>();
        for (Camp camp : campList) {
            if (camp.isCadetRegistered(normalized)) {
                attended.add(camp);
            }
        }
        return attended;
    }

    public int getTotalCampParticipations() {
        int total = 0;
        for (Camp camp : campList) {
            total += camp.getRegisteredCount();
        }
        return total;
    }

    public int getUniqueParticipatingCadetsCount() {
        HashSet<String> uniqueCadets = new HashSet<>();
        for (Camp camp : campList) {
            uniqueCadets.addAll(camp.getRegisteredCadets());
        }
        return uniqueCadets.size();
    }

    public void removeCadetFromAllCamps(String regtNo) {
        for (Camp camp : campList) {
            camp.removeCadet(regtNo);
        }
    }

    @Override
    public String getModuleName() {
        return "Camp Management";
    }

    @Override
    public void displaySummary() {
        System.out.println(
            "[" + getModuleName() + "] Total Camps: " + campList.size()
                + " | Total Enrollments: " + getTotalCampParticipations()
        );
    }

    @Override
    public int getTotalCount() {
        return campList.size();
    }
}
