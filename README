# NCC Management System Using Core Java

A beginner-friendly, menu-driven **Core Java Console Application** designed for **TYBSc Computer Science**. It manages NCC Cadets, Daily Parade Attendance, Camps, Cadet Dossiers, Unit Strength, Daily Routines, and a Unit Dashboard strictly in-memory using Core Java OOP principles, Collections (`ArrayList`, `HashMap`, `HashSet`), Interfaces, Abstract Classes, and Custom Exception Handling—with **zero** databases, JDBC, File I/O, Servlets, JSP, or external frameworks.

---

## 1. Project Architecture & Folder Structure

The project follows a clean, layered Core Java architecture:

1. **Model Layer**: Represents real-world NCC entities (`Person`, `Cadet`, `Camp`, `Attendance`, `Parade`) with encapsulation and constructor/setter validation.
2. **Abstraction & Contract Layer**: `ManagementInterface` defines common operations (`getModuleName()`, `displaySummary()`, `getTotalCount()`) implemented by all managers; `Person` is an `abstract class` inherited by `Cadet`.
3. **Exception Layer**: Custom checked exceptions (`CadetNotFoundException`, `DuplicateCadetException`, `InvalidCertificateException`, `InvalidAttendanceException`) plus standard `IllegalArgumentException` for input validation.
4. **Manager (Service) Layer**: Six dedicated managers (`CadetManager`, `AttendanceManager`, `CampManager`, `StrengthManager`, `RoutineManager`, `DossierManager`) backed by `ArrayList`, `HashMap`, and `HashSet`.
5. **Controller / Console UI Layer**: `Main.java` drives the interactive menu, displays the Unit Dashboard, seeds initial runtime sample data, and enforces `try-catch-finally` safety.

```text
ojt/
├── PROJECT_DOCUMENTATION.md
└── src/
    ├── Main.java
    ├── ManagementInterface.java
    ├── Person.java
    ├── Cadet.java
    ├── Camp.java
    ├── Attendance.java
    ├── Parade.java
    ├── CadetManager.java
    ├── AttendanceManager.java
    ├── CampManager.java
    ├── StrengthManager.java
    ├── RoutineManager.java
    ├── DossierManager.java
    ├── CadetNotFoundException.java
    ├── DuplicateCadetException.java
    ├── InvalidCertificateException.java
    └── InvalidAttendanceException.java
```

---

## 2. Core Java Concepts Mapped to Code

| Concept | Implementation in Project |
| :--- | :--- |
| **Class & Object** | `Cadet`, `Camp`, `Attendance`, `Parade`, and all `*Manager` classes instantiated at runtime |
| **Interface** | `ManagementInterface` implemented by all 6 manager classes |
| **Inheritance** | `Cadet extends Person`; all 4 custom exceptions `extends Exception` |
| **Basic Abstraction** | `abstract class Person` with abstract methods `getRole()` and `displayDetails()`; `ManagementInterface` |
| **Encapsulation** | `private` instance variables with validating getters/setters in all model classes |
| **Polymorphism** | `@Override` of `getRole()`, `displayDetails()`, `toString()` in `Cadet`; `ManagementInterface[] modules` array in `Main`; overloaded constructors in `Person` & `Cadet` |
| **`ArrayList`** | Ordered lists in `CadetManager`, `AttendanceManager`, `CampManager`, `RoutineManager`, `Camp.registeredCadets`, `Parade.activities` |
| **`HashMap`** | `cadetMap` (Regt No lookup in `CadetManager`), `campMap` (Camp ID lookup in `CampManager`), battalion & certificate strength counts in `StrengthManager` |
| **`HashSet`** | `regtNoSet` (no duplicate Regt No in `CadetManager`), `attendanceKeySet` (no duplicate `regtNo\|date` in `AttendanceManager`), `registeredCadetSet` (no duplicate camp registration in `Camp`) |
| **Exception Handling** | `try-catch-finally`, `throw`, `throws`, and 4 custom exception classes |

---

## 3. Class & Method Walkthrough

- **`Person.java`**: `abstract` base class storing `name` and `phone` (validated 10-digit or `"N/A"`). Declares `abstract String getRole()` and `abstract void displayDetails()`.
- **`Cadet.java`**: Extends `Person`. Stores `regtNo`, `battalion`, `certificate` (`A`, `B`, or `C`). `validateRegtNo()` normalizes and validates 4–20 alphanumeric characters (`-`, `/` allowed); `validateCertificate()` throws `InvalidCertificateException` for invalid values. Overrides `getRole()`, `displayDetails()`, and `toString()`.
- **`Camp.java`**: Stores `campId`, `campName`, `campDate` (validated via `Attendance.validateDate`), `location`, and tracks enrolled cadets with `ArrayList<String>` + `HashSet<String>`. `registerCadet()` throws `DuplicateCadetException` if already enrolled.
- **`Attendance.java`**: Stores `regtNo`, `date`, and `status` (`PRESENT` or `ABSENT`, accepting `P`/`A`). Throws `InvalidAttendanceException` on invalid status and `IllegalArgumentException` on invalid `YYYY-MM-DD` date.
- **`Parade.java`**: Stores `paradeId`, `date`, `time` (`HH:MM` via `LocalTime.parse`), `location`, and selected `activities` from `STANDARD_ACTIVITIES` (Physical Training, Drill Practice, Yoga Activities, Map Reading Practice, Training Theory Sessions).
- **`ManagementInterface.java`**: Common contract declaring `getModuleName()`, `displaySummary()`, and `getTotalCount()`.
- **`CadetManager.java`**: Maintains `cadetList` (`ArrayList`), `cadetMap` (`HashMap`), and `regtNoSet` (`HashSet`). Provides `addCadet()`, `searchCadet()`, `updateCadet()` (validates inputs before applying changes), `deleteCadet()`, and `viewAllCadets()`.
- **`AttendanceManager.java`**: Maintains `attendanceList` (`ArrayList`) and `attendanceKeys` (`HashSet` of `"REGTNO|DATE"`). Methods include `markAttendance()`, `viewAttendanceHistory()`, `viewAttendanceByCadet()`, `viewAttendanceByDate()`, `calculateAttendancePercentage()`, `getPresentCountOnDate()`, `getAbsentCountOnDate()`, `getAverageAttendancePercentage()`, and `removeAttendanceForCadet()`.
- **`CampManager.java`**: Maintains `campList` (`ArrayList`) and `campMap` (`HashMap`). Methods include `addCamp()`, `getCampById()`, `viewAllCamps()`, `registerCadetForCamp()`, `viewCampParticipants()`, `getCampsAttendedByCadet()`, and `removeCadetFromAllCamps()`.
- **`RoutineManager.java`**: Maintains `paradeList` (`ArrayList`). Provides `addParadeRoutine()`, `getParadesOnDate()`, `viewDailyRoutines()`, `viewUpcomingRoutines()`, and `viewAllRoutines()`.
- **`StrengthManager.java`**: Computes total cadet strength, `HashMap<String, Integer>` battalion-wise strength, `HashMap<String, Integer>` certificate-wise strength, daily present/absent counts, camp participation, and prints the unit strength report.
- **`DossierManager.java`**: Builds the complete Cadet Dossier combining personal details, attendance stats (`total`, `attended`, `missed`, `%`), camps attended, and `evaluatePerformance()`.
- **`Main.java`**: Console menu controller with `seedSampleData()`, `displayDashboard()`, module submenu handlers, safe `readMenuChoice()`, and `try-catch-finally` error handling.

---

## 4. How to Run in VS Code

### Prerequisites
- **JDK 17 or newer** (verified on Java 25 LTS) installed and added to `PATH`.
- **VS Code** with **Extension Pack for Java** (optional if using terminal).

### Method 1: Using VS Code Integrated Terminal (Recommended)
1. Open the project folder (`ojt`) in VS Code.
2. Open the terminal (`Ctrl + \`` or `Terminal -> New Terminal`).
3. Navigate to `src` and compile & run:
   ```bash
   cd src
   javac *.java
   java Main
   ```

### Method 2: Using VS Code "Run" Button
1. Open `src/Main.java` in VS Code.
2. Click the **Run** CodeLens button directly above `public static void main(String[] args)` (or press `F5` / `Ctrl + F5`).
3. Interact with the menu in the VS Code Terminal panel.

---

## 5. Sample Output (Verified Runtime Execution)

```text
============================================================
        NCC MANAGEMENT SYSTEM (CORE JAVA CONSOLE APP)
============================================================

============================================================
                     NCC UNIT DASHBOARD
============================================================
Date                 : 2026-12-09
Total Cadets         : 5
Total Camps          : 2
Present Cadets Today : 3
Absent Cadets Today  : 1
Average Attendance   : 80.00%

Today's Parade:
  ID: PRD-1    | Date: 2026-12-09 | Time: 06:30 | Location: College Parade Ground  | Activities: Physical Training, Drill Practice, Yoga Activities

Battalion Strength:
  2 MAH ARTY         : 1 cadet(s)
  1 MAH BN           : 2 cadet(s)
  3 MAH GIRLS BN     : 2 cadet(s)

Module Overview (via ManagementInterface):
  [Cadet Management] Registered Cadets: 5
  [Attendance Management] Total Records: 9 | Unit Avg Attendance: 80.00%
  [Camp Management] Total Camps: 2 | Total Enrollments: 4
  [NCC Strength Management] Total Strength: 5 | Present Today: 3 | Absent Today: 1
  [Daily Routine Management] Scheduled Parades: 2
  [Cadet Dossier] Dossiers available for 5 cadet(s).
============================================================
```

Sample Cadet Dossier output:

```text
============================================================
                        CADET DOSSIER
============================================================
Cadet Name             : Aarav Kulkarni
Role                   : NCC Cadet (Cert C)
Contact Phone          : 9876543210
Registration Number    : MH24SDA1001
Battalion              : 1 MAH BN
NCC Certificate        : C
------------------------------------------------------------
Total Parades          : 2
Parades Attended       : 2
Parades Missed         : 0
Attendance Percentage  : 100.00%
------------------------------------------------------------
Camps Attended (2):
  - Annual Training Camp (ATC) [CMP-101] on 2026-12-12 at Pune Cantonment
  - Combined Annual Training Camp [CMP-102] on 2026-12-24 at Deolali Camp
------------------------------------------------------------
Performance Summary    : Exemplary (High discipline, >=85% attendance, active camp participation)
============================================================
```

---

## 6. Academic Deliverables (TYBSc Computer Science)

### 6.1 Project Synopsis
- **Project Title**: NCC Management System Using Core Java
- **Domain**: Institutional / Defence Cadet Administration (National Cadet Corps)
- **Technology Stack**: Core Java (SE) Console Application using OOPs, Interfaces, Abstract Classes, Collections Framework (`ArrayList`, `HashMap`, `HashSet`), `java.time` (`LocalDate`, `LocalTime`), and Custom Exception Handling.
- **Storage Model**: Strictly in-memory runtime objects and Collections (no database or file I/O).
- **Problem Statement**: NCC units in colleges manage cadet records, daily parade attendance, camp nominations, training routines, and strength reports manually in registers. Manual tracking makes calculating attendance percentages, avoiding duplicate entries, and assembling individual cadet dossiers slow and error-prone.
- **Proposed Solution**: A modular, crash-proof Core Java console system offering O(1) cadet lookup via `HashMap`, uniqueness guarantees via `HashSet`, automated dossier and unit-strength analytics, and strict input validation.

### 6.2 Introduction and Objectives
**Introduction**: The National Cadet Corps (NCC) instills discipline, leadership, and unity among college students. Efficient unit administration requires accurate tracking of cadet enrollments, certificate levels (`A`, `B`, `C`), parade attendance eligibility (typically 75%+), camp participation, and daily training schedules.

**Objectives**:
1. Apply Core Java OOP concepts (Encapsulation, Inheritance, Abstraction, Polymorphism) in a realistic system.
2. Demonstrate appropriate data-structure selection using `ArrayList`, `HashMap`, and `HashSet`.
3. Prevent runtime crashes and data corruption using custom exceptions and `try-catch-finally` blocks.
4. Automate attendance percentages, cadet dossiers, battalion/certificate strength breakdowns, and unit dashboard metrics.

### 6.3 Software and Hardware Requirements
- **Hardware Requirements**:
  - Processor: Dual-Core 1.6 GHz or higher (Intel / AMD / Apple Silicon)
  - RAM: 4 GB minimum (8 GB recommended)
  - Storage: 200 MB free disk space for JDK and IDE
  - Display: Standard monitor / terminal console
- **Software Requirements**:
  - Operating System: Windows 10/11, macOS, or Linux
  - JDK: Java Development Kit (JDK 17+ / JDK 25 LTS)
  - IDE / Editor: Visual Studio Code (with Extension Pack for Java) or any terminal + text editor

### 6.4 Module Descriptions
1. **Module 1 — Cadet Management**: Adds, displays, searches (`HashMap`), updates, and deletes cadets; prevents duplicate registration numbers with `HashSet` and validates `A`/`B`/`C` certificates.
2. **Module 2 — Attendance Management**: Marks daily `PRESENT`/`ABSENT` parade attendance, prevents duplicate `(regtNo, date)` records via `HashSet`, displays history by cadet/date, and computes attendance percentages.
3. **Module 3 — Camp Management**: Creates camps with auto-generated IDs (`CMP-101`, ...), displays camps, registers cadets without duplicates, and tracks camps attended per cadet.
4. **Module 4 — Cadet Dossier**: Aggregates personal details, parade statistics, attendance percentage, attended camps, and an automated performance summary for any cadet.
5. **Module 5 — NCC Strength Management**: Calculates total strength, battalion-wise strength (`HashMap`), certificate-wise strength (`A`/`B`/`C`), daily present/absent totals, and camp participation.
6. **Module 6 — Daily Routine Management**: Schedules parades with date, time, location, and multi-select training activities (PT, Drill, Yoga, Map Reading, Theory), and lists daily/upcoming schedules.
7. **Module 7 — Dashboard**: Displays real-time KPIs (total cadets, total camps, today's parade, present/absent today, average attendance, battalion strength) and polymorphic module summaries.

### 6.5 Class Diagram

```mermaid
classDiagram
    class ManagementInterface {
        <<interface>>
        +getModuleName() String
        +displaySummary() void
        +getTotalCount() int
    }

    class Person {
        <<abstract>>
        -String name
        -String phone
        +getRole()* String
        +displayDetails()* void
    }

    class Cadet {
        -String regtNo
        -String battalion
        -String certificate
        +getRole() String
        +displayDetails() void
    }

    class Camp {
        -String campId
        -String campName
        -String campDate
        -String location
        -ArrayList~String~ registeredCadets
        -HashSet~String~ registeredCadetSet
        +registerCadet(String) void
    }

    class Attendance {
        -String regtNo
        -String date
        -String status
    }

    class Parade {
        -String paradeId
        -String date
        -String time
        -String location
        -ArrayList~String~ activities
    }

    class CadetManager {
        -ArrayList~Cadet~ cadetList
        -HashMap~String,Cadet~ cadetMap
        -HashSet~String~ regtNoSet
    }

    class AttendanceManager {
        -ArrayList~Attendance~ attendanceList
        -HashSet~String~ attendanceKeys
    }

    class CampManager {
        -ArrayList~Camp~ campList
        -HashMap~String,Camp~ campMap
    }

    class RoutineManager {
        -ArrayList~Parade~ paradeList
    }

    class StrengthManager
    class DossierManager

    Person <|-- Cadet
    ManagementInterface <|.. CadetManager
    ManagementInterface <|.. AttendanceManager
    ManagementInterface <|.. CampManager
    ManagementInterface <|.. RoutineManager
    ManagementInterface <|.. StrengthManager
    ManagementInterface <|.. DossierManager

    CadetManager o-- Cadet
    AttendanceManager o-- Attendance
    CampManager o-- Camp
    RoutineManager o-- Parade
    AttendanceManager --> CadetManager
    CampManager --> CadetManager
    StrengthManager --> CadetManager
    StrengthManager --> AttendanceManager
    StrengthManager --> CampManager
    DossierManager --> CadetManager
    DossierManager --> AttendanceManager
    DossierManager --> CampManager
```

### 6.6 Use Case Diagram

```mermaid
flowchart LR
    ANO(["ANO / Unit Admin"])

    UC1["Manage Cadets (Add / View / Search / Update / Delete)"]
    UC2["Mark & View Parade Attendance"]
    UC3["Manage Camps & Enroll Cadets"]
    UC4["Generate Cadet Dossier"]
    UC5["View NCC Unit Strength Report"]
    UC6["Schedule & View Daily Parade Routines"]
    UC7["View Unit Dashboard"]

    ANO --> UC1
    ANO --> UC2
    ANO --> UC3
    ANO --> UC4
    ANO --> UC5
    ANO --> UC6
    ANO --> UC7
```

### 6.7 Data Flow Diagram (DFD)

**Level 0 (Context Diagram)**:

```mermaid
flowchart LR
    Admin["Unit Admin / ANO"] -->|Commands & Input Data| Sys(("NCC Management System"))
    Sys -->|Dashboard, Dossiers, Strength & Status Reports| Admin
```

**Level 1 (Module Data Flow)**:

```mermaid
flowchart TD
    Admin["Unit Admin / ANO"] --> M1["1.0 Cadet Management"]
    Admin --> M2["2.0 Attendance Management"]
    Admin --> M3["3.0 Camp Management"]
    Admin --> M6["6.0 Daily Routine"]

    M1 <--> D1[("Cadet Collections: List / Map / Set")]
    M2 <--> D2[("Attendance Collections: List / KeySet")]
    M3 <--> D3[("Camp Collections: List / Map")]
    M6 <--> D4[("Parade Schedule List")]

    D1 --> M4["4.0 Cadet Dossier"]
    D2 --> M4
    D3 --> M4

    D1 --> M5["5.0 Strength Management"]
    D2 --> M5
    D3 --> M5

    D1 --> M7["7.0 Dashboard"]
    D2 --> M7
    D3 --> M7
    D4 --> M7

    M4 -->|Dossier Report| Admin
    M5 -->|Unit Strength Report| Admin
    M7 -->|Live KPIs| Admin
```

### 6.8 Testing Documentation

| Test ID | Scenario / Input | Expected Result | Observed Result | Status |
| :--- | :--- | :--- | :--- | :--- |
| TC-01 | Menu input `"abc"`, `99`, or blank line | Caught without crash; error message shown | `[ERROR] Invalid menu selection...` | Pass |
| TC-02 | Add cadet `MH24SDA1006`, Cert `B` | Cadet stored in List, Map, and Set | `[SUCCESS] Cadet added` | Pass |
| TC-03 | Add duplicate Regt No `MH24SDA1001` | Throws `DuplicateCadetException` | `[ERROR] Duplicate cadet!...` | Pass |
| TC-04 | Invalid Regt No `X!` | Throws `IllegalArgumentException` | `[ERROR] Invalid registration number 'X!'...` | Pass |
| TC-05 | Invalid Certificate `Z` | Throws `InvalidCertificateException` | `[ERROR] Invalid NCC certificate 'Z'...` | Pass |
| TC-06 | Empty cadet name | Throws `IllegalArgumentException` | `[ERROR] Name cannot be empty.` | Pass |
| TC-07 | Search existing & missing cadet (`NOTFOUND99`) | Returns cadet / throws `CadetNotFoundException` | Found record / `[ERROR] Cadet not found...` | Pass |
| TC-08 | Update cadet & reject invalid update (`X`) | Valid update succeeds; invalid update keeps old data intact | Updated to `C`; `X` rejected | Pass |
| TC-09 | Mark duplicate attendance (`MH24SDA1001` today) | Throws `InvalidAttendanceException` | `[ERROR] Duplicate attendance!...` | Pass |
| TC-10 | Mark invalid status `LATE` or invalid date `2026-02-30` | Throws `InvalidAttendanceException` / `IllegalArgumentException` | Clean error messages, no crash | Pass |
| TC-11 | Register cadet to `CMP-103`, duplicate enroll, missing camp `CMP-999` | Enrolls once; rejects duplicate & missing camp | All 3 handled cleanly | Pass |
| TC-12 | Generate Cadet Dossier (`MH24SDA1001`) | Displays details, 100% attendance, 2 camps, Exemplary | Exact match | Pass |
| TC-13 | Unit Strength Report | Displays total, battalion map, A/B/C map, camp stats | Exact match | Pass |
| TC-14 | Add parade with invalid time `25:99`, empty location, activity `9` | Rejects each invalid input without crash | Exact error messages | Pass |
| TC-15 | Delete cadet `MH24SDA1006` & refresh Dashboard | Removes cadet and cleans camp enrollments | Total cadets `6 -> 5`, enrollments `5 -> 4` | Pass |

---

## 7. 30 Core Java Viva Questions & Answers

1. **What is Core Java?**
   Core Java (Java SE) refers to the fundamental features of Java used to build standalone applications—OOP, Collections, Exception Handling, Generics, and basic standard libraries (`java.lang`, `java.util`, `java.time`).
2. **Why is `Person` declared as `abstract` in this project?**
   Because a generic `Person` should not be instantiated directly; only concrete roles like `Cadet` exist, and `Person` enforces that subclasses implement `getRole()` and `displayDetails()`.
3. **Where is Inheritance used in this project?**
   `Cadet extends Person`, inheriting `name` and `phone` and adding `regtNo`, `battalion`, and `certificate`. Custom exceptions also inherit from `Exception`.
4. **How is Encapsulation achieved?**
   All model fields (`name`, `regtNo`, `battalion`, `certificate`, `status`, etc.) are declared `private` and accessed/modified strictly through validating constructors, getters, and setters.
5. **Give two examples of Polymorphism in this project.**
   (1) Runtime Polymorphism via method overriding: `Cadet` overrides `getRole()`, `displayDetails()`, and `toString()`, and all 6 managers implement `ManagementInterface` methods (`displaySummary()` invoked through a `ManagementInterface[]` array in `Main`). (2) Compile-time Polymorphism via constructor overloading in `Person` and `Cadet`.
6. **What is the difference between an abstract class and an interface here?**
   `Person` (`abstract class`) holds state (`name`, `phone`) and constructors shared by subclasses, whereas `ManagementInterface` defines a common behavioral contract (`getModuleName()`, `displaySummary()`, `getTotalCount()`) across unrelated manager classes.
7. **Why did you use `ArrayList`, `HashMap`, and `HashSet` together in `CadetManager`?**
   `ArrayList` preserves insertion order for listing all cadets, `HashMap` gives O(1) lookup by `regtNo`, and `HashSet` explicitly guards against duplicate registration numbers.
8. **What is the time complexity of searching a cadet in `HashMap` vs `ArrayList`?**
   `HashMap.get(regtNo)` is O(1) on average, whereas scanning an `ArrayList` linearly is O(n).
9. **How does `HashSet` prevent duplicate attendance for the same cadet and date?**
   `AttendanceManager` builds a composite key `regtNo + "|" + date` and checks `attendanceKeySet.contains(key)` before adding a new `Attendance` object.
10. **What is the difference between checked and unchecked exceptions?**
    Checked exceptions (`Exception` subclasses like `CadetNotFoundException`) are checked at compile time and must be handled or declared with `throws`. Unchecked exceptions (`RuntimeException` subclasses like `IllegalArgumentException`) are checked at runtime.
11. **What is the difference between `throw` and `throws`?**
    `throw` explicitly throws an exception object inside a method (`throw new CadetNotFoundException(...)`), whereas `throws` declares in the method signature which checked exceptions a method may propagate to its caller.
12. **Why did you create custom exceptions instead of using `Exception` everywhere?**
    Custom exceptions (`DuplicateCadetException`, `InvalidCertificateException`, etc.) clearly communicate specific domain failures and allow callers to handle each error case distinctly.
13. **What is the role of the `finally` block in `Main.java`?**
    The `finally` block always executes whether an exception occurred or not—used to display operation completion status in submenus and to close the `Scanner` resource safely when exiting `run()`.
14. **Why does each custom exception define `serialVersionUID`?**
    Because `Exception` implements `Serializable`, defining `private static final long serialVersionUID = 1L;` avoids compiler `-Xlint:serial` warnings.
15. **Why did you avoid calling public non-final setters from constructors?**
    Calling overridable setters inside a constructor causes a `this-escape` risk if a subclass overrides the setter before its own fields are initialized. Using `private static` validation helpers avoids this completely.
16. **How do `getAllCadets()` and `getRegisteredCadets()` protect internal collections?**
    They return a defensive copy (`new ArrayList<>(cadetList)`) so external callers cannot accidentally corrupt the manager's internal list.
17. **How does `updateCadet()` ensure atomic updates?**
    It constructs a temporary validated `Cadet` probe before mutating the real `Cadet` object, so if validation fails (e.g., invalid certificate), the original cadet remains unchanged.
18. **Why do you iterate backward when deleting attendance records in `removeAttendanceForCadet()`?**
    Iterating from `size() - 1` down to `0` lets us safely call `attendanceList.remove(i)` without skipping elements or causing `ConcurrentModificationException`.
19. **Why did you read all console input using `scanner.nextLine()` instead of `nextInt()`?**
    Mixing `nextInt()` and `nextLine()` leaves a trailing newline `\n` in the input buffer, causing the next `nextLine()` to read an empty string. Reading lines and parsing with `Integer.parseInt()` avoids that bug.
20. **How are dates and times validated without external libraries?**
    Using Java's built-in `java.time.LocalDate.parse()` and `java.time.LocalTime.parse()`, which validate strict `YYYY-MM-DD` / `HH:MM` format and real calendar constraints (e.g., rejecting `2026-02-30` or `25:99`).
21. **Why is `regtNo` declared `final` in `Cadet` and `campId` declared `final` in `Camp`?**
    Registration numbers and camp IDs are primary lookup keys in `HashMap` and `HashSet`; making them immutable prevents key mismatch bugs after insertion.
22. **What happens in `StrengthManager` if `map.getOrDefault(bn, 0) + 1` is called?**
    If the battalion already exists in the `HashMap`, it increments its current count; otherwise it defaults to `0` and stores `1`.
23. **How does `DossierManager` calculate cadet performance?**
    It fetches attendance percentage from `AttendanceManager` and camp count from `CampManager`, rating cadets with `>= 85%` attendance and `>= 1` camp as `Exemplary`, `>= 75%` as `Good`, `>= 50%` as `Satisfactory`, and below `50%` as `Needs Attention`.
24. **What is method overriding vs method overloading?**
    Overriding redefines a superclass/interface method with the same signature in a subclass (`@Override displayDetails()`). Overloading defines multiple constructors/methods with the same name but different parameter lists (`Person(name)` and `Person(name, phone)`).
25. **Why is `String` immutable in Java, and why is it safe as a `HashMap` key?**
    Because a `String`'s value and cached hashcode cannot change after creation, ensuring `HashMap` and `HashSet` buckets remain consistent.
26. **What happens if a cadet is deleted who already had attendance and camp enrollments?**
    `Main` coordinates deleting the cadet from `CadetManager`, removing their attendance history from `AttendanceManager`, and removing their `regtNo` from all camps in `CampManager`, preventing orphan records.
27. **What is the difference between `==` and `.equals()` in Java?**
    `==` compares object references (memory addresses), while `.equals()` compares logical values (e.g., comparing normalized strings like `"PRESENT"`).
28. **How does `RoutineManager` sort upcoming parade schedules?**
    Using `ArrayList.sort(Comparator.comparing(Parade::getDate).thenComparing(Parade::getTime))`, which sorts chronologically because ISO `YYYY-MM-DD` and `HH:MM` strings sort lexicographically.
29. **Why is there no permanent storage in this project?**
    Per project scope, all records live in temporary in-memory Collections (`ArrayList`, `HashMap`, `HashSet`) during runtime, keeping focus on Core Java fundamentals without JDBC or File I/O.
30. **How could this project be extended in the future without rewriting business logic?**
    Because business logic is separated into manager classes behind `ManagementInterface`, a JDBC/database persistence layer or web/GUI frontend can be plugged into the existing managers cleanly.
