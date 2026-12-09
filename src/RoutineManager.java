import java.util.ArrayList;
import java.util.Comparator;

/**
 * Manages daily and upcoming NCC parade routines and training activities.
 */
public class RoutineManager implements ManagementInterface {
    private final ArrayList<Parade> paradeList = new ArrayList<>();
    private int nextParadeNumber = 1;

    public Parade addParadeRoutine(String date, String time, String location, ArrayList<String> activities) {
        String paradeId = "PRD-" + nextParadeNumber;
        Parade parade = new Parade(paradeId, date, time, location, activities);
        nextParadeNumber++;
        paradeList.add(parade);
        return parade;
    }

    public ArrayList<Parade> getParadesOnDate(String date) {
        String validDate = Attendance.validateDate(date);
        ArrayList<Parade> result = new ArrayList<>();
        for (Parade parade : paradeList) {
            if (parade.getDate().equals(validDate)) {
                result.add(parade);
            }
        }
        result.sort(Comparator.comparing(Parade::getTime));
        return result;
    }

    public void viewDailyRoutines(String date) {
        String validDate = Attendance.validateDate(date);
        ArrayList<Parade> daily = getParadesOnDate(validDate);
        System.out.println("Daily Parade Routine for " + validDate + ":");
        if (daily.isEmpty()) {
            System.out.println("  No parade routine scheduled for " + validDate + ".");
            return;
        }
        for (Parade parade : daily) {
            System.out.println("  " + parade);
        }
    }

    public void viewUpcomingRoutines(String fromDate) {
        String validDate = Attendance.validateDate(fromDate);
        ArrayList<Parade> upcoming = new ArrayList<>();
        for (Parade parade : paradeList) {
            if (parade.getDate().compareTo(validDate) >= 0) {
                upcoming.add(parade);
            }
        }
        upcoming.sort(Comparator.comparing(Parade::getDate).thenComparing(Parade::getTime));

        System.out.println("Upcoming Parade Routines (from " + validDate + "):");
        if (upcoming.isEmpty()) {
            System.out.println("  No upcoming routines scheduled.");
            return;
        }
        for (Parade parade : upcoming) {
            System.out.println("  " + parade);
        }
    }

    public void viewAllRoutines() {
        if (paradeList.isEmpty()) {
            System.out.println("No parade routines added yet.");
            return;
        }
        ArrayList<Parade> sorted = new ArrayList<>(paradeList);
        sorted.sort(Comparator.comparing(Parade::getDate).thenComparing(Parade::getTime));
        System.out.println("----------------------------------------------------------------------------------------------------");
        for (Parade parade : sorted) {
            System.out.println(parade);
        }
        System.out.println("----------------------------------------------------------------------------------------------------");
    }

    @Override
    public String getModuleName() {
        return "Daily Routine Management";
    }

    @Override
    public void displaySummary() {
        System.out.println("[" + getModuleName() + "] Scheduled Parades: " + paradeList.size());
    }

    @Override
    public int getTotalCount() {
        return paradeList.size();
    }
}
