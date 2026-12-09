import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

/**
 * Entry point and console menu controller for the NCC Management System.
 * Connects all 7 modules in-memory using Core Java Collections, OOP, and Exception Handling.
 */
public class Main {
    private final CadetManager cadetManager = new CadetManager();
    private final AttendanceManager attendanceManager = new AttendanceManager(cadetManager);
    private final CampManager campManager = new CampManager(cadetManager);
    private final RoutineManager routineManager = new RoutineManager();
    private final StrengthManager strengthManager = new StrengthManager(cadetManager, attendanceManager, campManager);
    private final DossierManager dossierManager = new DossierManager(cadetManager, attendanceManager, campManager);

    private final ManagementInterface[] modules = {
        cadetManager, attendanceManager, campManager, strengthManager, routineManager, dossierManager
    };

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        seedSampleData();

        System.out.println("============================================================");
        System.out.println("        NCC MANAGEMENT SYSTEM (CORE JAVA CONSOLE APP)       ");
        System.out.println("============================================================");

        try {
            boolean running = true;
            displayDashboard();

            while (running) {
                printMainMenu();
                try {
                    int choice = readMenuChoice(scanner, 0, 7);
                    switch (choice) {
                        case 1:
                            handleCadetMenu(scanner);
                            break;
                        case 2:
                            handleAttendanceMenu(scanner);
                            break;
                        case 3:
                            handleCampMenu(scanner);
                            break;
                        case 4:
                            handleCadetDossier(scanner);
                            break;
                        case 5:
                            handleStrengthReport(scanner);
                            break;
                        case 6:
                            handleRoutineMenu(scanner);
                            break;
                        case 7:
                            displayDashboard();
                            break;
                        case 0:
                            running = false;
                            System.out.println("Exiting NCC Management System. Jai Hind!");
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid menu selection.");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("[ERROR] " + e.getMessage());
                } catch (RuntimeException e) {
                    if (e.getMessage() != null && e.getMessage().equals("INPUT_CLOSED")) {
                        running = false;
                        System.out.println("\nInput stream closed. Exiting NCC Management System.");
                    } else {
                        System.out.println("[ERROR] Unexpected input error: " + e.getMessage());
                    }
                }
            }
        } finally {
            scanner.close();
        }
    }

    private void printMainMenu() {
        System.out.println("\n--- MAIN NAVIGATION ---");
        System.out.println("1. Cadet Management");
        System.out.println("2. Attendance Management");
        System.out.println("3. Camp Management");
        System.out.println("4. Cadet Dossier");
        System.out.println("5. NCC Strength Management");
        System.out.println("6. Daily Routine Management");
        System.out.println("7. View Dashboard");
        System.out.println("0. Exit");
        System.out.print("Enter your choice (0-7): ");
    }

    private int readMenuChoice(Scanner scanner, int min, int max) {
        String raw = readLine(scanner).trim();
        if (raw.isEmpty()) {
            throw new IllegalArgumentException("Invalid menu selection! Choice cannot be empty.");
        }
        int choice;
        try {
            choice = Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid menu selection '" + raw + "'! Please enter a number.");
        }
        if (choice < min || choice > max) {
            throw new IllegalArgumentException(
                "Invalid menu selection! Please choose between " + min + " and " + max + "."
            );
        }
        return choice;
    }

    private String readLine(Scanner scanner) {
        if (!scanner.hasNextLine()) {
            throw new RuntimeException("INPUT_CLOSED");
        }
        return scanner.nextLine();
    }

    private void displayDashboard() {
        String today = LocalDate.now().toString();
        ArrayList<Parade> todaysParades = routineManager.getParadesOnDate(today);
        HashMap<String, Integer> battalionStrength = strengthManager.getBattalionWiseStrength();

        System.out.println("\n============================================================");
        System.out.println("                     NCC UNIT DASHBOARD                     ");
        System.out.println("============================================================");
        System.out.println("Date                 : " + today);
        System.out.println("Total Cadets         : " + cadetManager.getTotalCount());
        System.out.println("Total Camps          : " + campManager.getTotalCount());
        System.out.println("Present Cadets Today : " + attendanceManager.getPresentCountOnDate(today));
        System.out.println("Absent Cadets Today  : " + attendanceManager.getAbsentCountOnDate(today));
        System.out.printf("Average Attendance   : %.2f%%%n", attendanceManager.getAverageAttendancePercentage());

        System.out.println("\nToday's Parade:");
        if (todaysParades.isEmpty()) {
            System.out.println("  No parade scheduled for today.");
        } else {
            for (Parade parade : todaysParades) {
                System.out.println("  " + parade);
            }
        }

        System.out.println("\nBattalion Strength:");
        if (battalionStrength.isEmpty()) {
            System.out.println("  No battalions available.");
        } else {
            for (String battalion : battalionStrength.keySet()) {
                System.out.printf("  %-18s : %d cadet(s)%n", battalion, battalionStrength.get(battalion));
            }
        }

        System.out.println("\nModule Overview (via ManagementInterface):");
        for (ManagementInterface module : modules) {
            System.out.print("  ");
            module.displaySummary();
        }
        System.out.println("============================================================");
    }

    private void handleCadetMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- MODULE 1: CADET MANAGEMENT ---");
            System.out.println("1. Add New Cadet");
            System.out.println("2. View All Cadets");
            System.out.println("3. Search Cadet by Regt No (HashMap)");
            System.out.println("4. Update Cadet Details");
            System.out.println("5. Delete Cadet");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice (0-5): ");

            try {
                int choice = readMenuChoice(scanner, 0, 5);
                switch (choice) {
                    case 1:
                        System.out.print("Enter Cadet Name: ");
                        String name = readLine(scanner);
                        System.out.print("Enter Phone (10 digits or leave blank): ");
                        String phone = readLine(scanner);
                        System.out.print("Enter Registration Number (e.g., MH24SDA1006): ");
                        String regtNo = readLine(scanner);
                        System.out.print("Enter Battalion (e.g., 1 MAH BN): ");
                        String battalion = readLine(scanner);
                        System.out.print("Enter NCC Certificate (A / B / C): ");
                        String cert = readLine(scanner);

                        Cadet cadet = new Cadet(name, phone, regtNo, battalion, cert);
                        cadetManager.addCadet(cadet);
                        System.out.println("[SUCCESS] Cadet added: " + cadet);
                        break;
                    case 2:
                        cadetManager.viewAllCadets();
                        break;
                    case 3:
                        System.out.print("Enter Registration Number to search: ");
                        Cadet found = cadetManager.searchCadet(readLine(scanner));
                        System.out.println("Cadet Found:");
                        found.displayDetails();
                        System.out.println("Role: " + found.getRole());
                        break;
                    case 4:
                        System.out.print("Enter Registration Number to update: ");
                        String updateRegt = readLine(scanner);
                        Cadet existing = cadetManager.searchCadet(updateRegt);
                        System.out.println("Current Details: " + existing);
                        System.out.print("New Name (leave blank to keep '" + existing.getName() + "'): ");
                        String newName = readLine(scanner);
                        System.out.print("New Phone (leave blank to keep '" + existing.getPhone() + "'): ");
                        String newPhone = readLine(scanner);
                        System.out.print("New Battalion (leave blank to keep '" + existing.getBattalion() + "'): ");
                        String newBattalion = readLine(scanner);
                        System.out.print("New Certificate A/B/C (leave blank to keep '" + existing.getCertificate() + "'): ");
                        String newCert = readLine(scanner);

                        cadetManager.updateCadet(updateRegt, newName, newPhone, newBattalion, newCert);
                        System.out.println("[SUCCESS] Cadet updated: " + cadetManager.searchCadet(updateRegt));
                        break;
                    case 5:
                        System.out.print("Enter Registration Number to delete: ");
                        String deleteRegt = readLine(scanner);
                        cadetManager.deleteCadet(deleteRegt);
                        attendanceManager.removeAttendanceForCadet(deleteRegt);
                        campManager.removeCadetFromAllCamps(deleteRegt);
                        System.out.println("[SUCCESS] Cadet " + deleteRegt.trim().toUpperCase() + " deleted.");
                        break;
                    case 0:
                        back = true;
                        break;
                }
            } catch (DuplicateCadetException | CadetNotFoundException | InvalidCertificateException
                     | IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            } finally {
                if (!back) {
                    System.out.println("-- Cadet Operation Complete --");
                }
            }
        }
    }

    private void handleAttendanceMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- MODULE 2: ATTENDANCE MANAGEMENT ---");
            System.out.println("1. Mark Daily Parade Attendance");
            System.out.println("2. View All Attendance History");
            System.out.println("3. View Attendance by Cadet");
            System.out.println("4. View Attendance by Date");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice (0-4): ");

            try {
                int choice = readMenuChoice(scanner, 0, 4);
                switch (choice) {
                    case 1:
                        System.out.print("Enter Cadet Registration Number: ");
                        String regtNo = readLine(scanner);
                        System.out.print("Enter Parade Date (YYYY-MM-DD, leave blank for today): ");
                        String dateInput = readLine(scanner);
                        String date = dateInput.trim().isEmpty() ? LocalDate.now().toString() : dateInput;
                        System.out.print("Enter Status (PRESENT/P or ABSENT/A): ");
                        String status = readLine(scanner);

                        attendanceManager.markAttendance(regtNo, date, status);
                        System.out.println("[SUCCESS] Attendance marked for " + regtNo.trim().toUpperCase() + " on "
                                + Attendance.validateDate(date));
                        break;
                    case 2:
                        attendanceManager.viewAttendanceHistory();
                        break;
                    case 3:
                        System.out.print("Enter Cadet Registration Number: ");
                        attendanceManager.viewAttendanceByCadet(readLine(scanner));
                        break;
                    case 4:
                        System.out.print("Enter Date (YYYY-MM-DD, leave blank for today): ");
                        String queryDate = readLine(scanner);
                        String resolvedDate = queryDate.trim().isEmpty() ? LocalDate.now().toString() : queryDate;
                        attendanceManager.viewAttendanceByDate(resolvedDate);
                        break;
                    case 0:
                        back = true;
                        break;
                }
            } catch (CadetNotFoundException | InvalidAttendanceException | IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            } finally {
                if (!back) {
                    System.out.println("-- Attendance Operation Complete --");
                }
            }
        }
    }

    private void handleCampMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- MODULE 3: CAMP MANAGEMENT ---");
            System.out.println("1. Add New Camp");
            System.out.println("2. View All Camps");
            System.out.println("3. Register Cadet for Camp");
            System.out.println("4. View Camp Participants");
            System.out.println("5. View Camps Attended by Cadet");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice (0-5): ");

            try {
                int choice = readMenuChoice(scanner, 0, 5);
                switch (choice) {
                    case 1:
                        System.out.print("Enter Camp Name: ");
                        String campName = readLine(scanner);
                        System.out.print("Enter Camp Date (YYYY-MM-DD): ");
                        String campDate = readLine(scanner);
                        System.out.print("Enter Camp Location: ");
                        String location = readLine(scanner);

                        Camp created = campManager.addCamp(campName, campDate, location);
                        System.out.println("[SUCCESS] Camp created: " + created);
                        break;
                    case 2:
                        campManager.viewAllCamps();
                        break;
                    case 3:
                        System.out.print("Enter Camp ID (e.g., CMP-101): ");
                        String campId = readLine(scanner);
                        System.out.print("Enter Cadet Registration Number: ");
                        String regtNo = readLine(scanner);
                        campManager.registerCadetForCamp(campId, regtNo);
                        System.out.println("[SUCCESS] Cadet registered for camp " + campId.trim().toUpperCase() + ".");
                        break;
                    case 4:
                        System.out.print("Enter Camp ID: ");
                        campManager.viewCampParticipants(readLine(scanner));
                        break;
                    case 5:
                        System.out.print("Enter Cadet Registration Number: ");
                        String searchRegt = readLine(scanner);
                        Cadet cadet = cadetManager.searchCadet(searchRegt);
                        ArrayList<Camp> camps = campManager.getCampsAttendedByCadet(cadet.getRegtNo());
                        System.out.println("Camps attended by " + cadet.getName() + " (" + cadet.getRegtNo() + "):");
                        if (camps.isEmpty()) {
                            System.out.println("  No camps recorded.");
                        } else {
                            for (Camp camp : camps) {
                                System.out.println("  - " + camp);
                            }
                        }
                        break;
                    case 0:
                        back = true;
                        break;
                }
            } catch (CadetNotFoundException | DuplicateCadetException | IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            } finally {
                if (!back) {
                    System.out.println("-- Camp Operation Complete --");
                }
            }
        }
    }

    private void handleCadetDossier(Scanner scanner) {
        System.out.println("\n--- MODULE 4: CADET DOSSIER ---");
        try {
            System.out.print("Enter Cadet Registration Number: ");
            dossierManager.displayCadetDossier(readLine(scanner));
        } catch (CadetNotFoundException | IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } finally {
            System.out.println("-- Dossier Lookup Complete --");
        }
    }

    private void handleStrengthReport(Scanner scanner) {
        System.out.println("\n--- MODULE 5: NCC STRENGTH MANAGEMENT ---");
        try {
            System.out.print("Enter Date for Attendance Strength (YYYY-MM-DD, leave blank for today): ");
            String inputDate = readLine(scanner);
            String date = inputDate.trim().isEmpty() ? LocalDate.now().toString() : inputDate;
            strengthManager.displayUnitStrengthReport(date);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } finally {
            System.out.println("-- Strength Report Complete --");
        }
    }

    private void handleRoutineMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- MODULE 6: DAILY ROUTINE MANAGEMENT ---");
            System.out.println("1. Add Daily Parade Schedule");
            System.out.println("2. View Daily Routine (by Date)");
            System.out.println("3. View Upcoming Routines");
            System.out.println("4. View All Routines");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice (0-4): ");

            try {
                int choice = readMenuChoice(scanner, 0, 4);
                switch (choice) {
                    case 1:
                        System.out.print("Enter Parade Date (YYYY-MM-DD, leave blank for today): ");
                        String rawDate = readLine(scanner);
                        String date = rawDate.trim().isEmpty() ? LocalDate.now().toString() : rawDate;
                        System.out.print("Enter Parade Time (24-hr HH:MM, e.g., 06:30): ");
                        String time = readLine(scanner);
                        System.out.print("Enter Parade Location: ");
                        String location = readLine(scanner);

                        System.out.println("Select Parade Activities (enter comma-separated numbers, e.g., 1,2,5):");
                        for (int i = 0; i < Parade.STANDARD_ACTIVITIES.length; i++) {
                            System.out.println("  " + (i + 1) + ". " + Parade.STANDARD_ACTIVITIES[i]);
                        }
                        System.out.print("Activity numbers: ");
                        ArrayList<String> selectedActivities = parseActivitySelections(readLine(scanner));

                        Parade parade = routineManager.addParadeRoutine(date, time, location, selectedActivities);
                        System.out.println("[SUCCESS] Parade routine added: " + parade);
                        break;
                    case 2:
                        System.out.print("Enter Date (YYYY-MM-DD, leave blank for today): ");
                        String dailyDate = readLine(scanner);
                        routineManager.viewDailyRoutines(
                            dailyDate.trim().isEmpty() ? LocalDate.now().toString() : dailyDate
                        );
                        break;
                    case 3:
                        routineManager.viewUpcomingRoutines(LocalDate.now().toString());
                        break;
                    case 4:
                        routineManager.viewAllRoutines();
                        break;
                    case 0:
                        back = true;
                        break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            } finally {
                if (!back) {
                    System.out.println("-- Routine Operation Complete --");
                }
            }
        }
    }

    private ArrayList<String> parseActivitySelections(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Please select at least one parade activity.");
        }
        ArrayList<String> chosen = new ArrayList<>();
        String[] parts = input.split(",");
        for (String part : parts) {
            String trimmed = part.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            int idx;
            try {
                idx = Integer.parseInt(trimmed);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid activity selection '" + trimmed + "'. Use numbers 1-5.");
            }
            if (idx < 1 || idx > Parade.STANDARD_ACTIVITIES.length) {
                throw new IllegalArgumentException(
                    "Activity choice " + idx + " out of range (1-" + Parade.STANDARD_ACTIVITIES.length + ")."
                );
            }
            String activity = Parade.STANDARD_ACTIVITIES[idx - 1];
            if (!chosen.contains(activity)) {
                chosen.add(activity);
            }
        }
        if (chosen.isEmpty()) {
            throw new IllegalArgumentException("Please select at least one valid activity.");
        }
        return chosen;
    }

    private void seedSampleData() {
        String today = LocalDate.now().toString();
        String yesterday = LocalDate.now().minusDays(1).toString();
        String upcoming = LocalDate.now().plusDays(3).toString();

        try {
            cadetManager.addCadet(new Cadet("Aarav Kulkarni", "9876543210", "MH24SDA1001", "1 MAH BN", "C"));
            cadetManager.addCadet(new Cadet("Priya Deshmukh", "9876543211", "MH24SWA1002", "3 MAH GIRLS BN", "B"));
            cadetManager.addCadet(new Cadet("Rohan Patil", "9876543212", "MH24SDA1003", "1 MAH BN", "B"));
            cadetManager.addCadet(new Cadet("Sneha Joshi", "9876543213", "MH24SWA1004", "3 MAH GIRLS BN", "A"));
            cadetManager.addCadet(new Cadet("Vikram Shinde", "9876543214", "MH24SDA1005", "2 MAH ARTY", "C"));

            attendanceManager.markAttendance("MH24SDA1001", yesterday, "PRESENT");
            attendanceManager.markAttendance("MH24SWA1002", yesterday, "PRESENT");
            attendanceManager.markAttendance("MH24SDA1003", yesterday, "ABSENT");
            attendanceManager.markAttendance("MH24SWA1004", yesterday, "PRESENT");
            attendanceManager.markAttendance("MH24SDA1005", yesterday, "PRESENT");

            attendanceManager.markAttendance("MH24SDA1001", today, "PRESENT");
            attendanceManager.markAttendance("MH24SWA1002", today, "PRESENT");
            attendanceManager.markAttendance("MH24SDA1003", today, "PRESENT");
            attendanceManager.markAttendance("MH24SWA1004", today, "ABSENT");

            Camp atc = campManager.addCamp("Annual Training Camp (ATC)", upcoming, "Pune Cantonment");
            Camp catc = campManager.addCamp("Combined Annual Training Camp", LocalDate.now().plusDays(15).toString(), "Deolali Camp");

            campManager.registerCadetForCamp(atc.getCampId(), "MH24SDA1001");
            campManager.registerCadetForCamp(atc.getCampId(), "MH24SWA1002");
            campManager.registerCadetForCamp(catc.getCampId(), "MH24SDA1001");
            campManager.registerCadetForCamp(catc.getCampId(), "MH24SDA1005");

            ArrayList<String> todayActivities = new ArrayList<>();
            todayActivities.add(Parade.STANDARD_ACTIVITIES[0]); // Physical Training
            todayActivities.add(Parade.STANDARD_ACTIVITIES[1]); // Drill Practice
            todayActivities.add(Parade.STANDARD_ACTIVITIES[2]); // Yoga Activities
            routineManager.addParadeRoutine(today, "06:30", "College Parade Ground", todayActivities);

            ArrayList<String> upcomingActivities = new ArrayList<>();
            upcomingActivities.add(Parade.STANDARD_ACTIVITIES[3]); // Map Reading Practice
            upcomingActivities.add(Parade.STANDARD_ACTIVITIES[4]); // Training Theory Sessions
            routineManager.addParadeRoutine(upcoming, "07:00", "NCC Unit Ground & Hall", upcomingActivities);
        } catch (Exception e) {
            System.out.println("[WARN] Seed initialization error: " + e.getMessage());
        }
    }
}
