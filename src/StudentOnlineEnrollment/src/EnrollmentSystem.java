
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class EnrollmentSystem {

    private final Scanner scanner = new Scanner(System.in);

    private final ArrayList<Student> students = new ArrayList<>();
    private final ArrayList<Subject> subjects = new ArrayList<>();
    private final ArrayList<Block> blocks = new ArrayList<>();

    private final EnrollmentSchedule schedule = new EnrollmentSchedule();
    private final Administrator admin = new Administrator();
    private final AcademicAdviser adviser = new AcademicAdviser();

    private boolean running = true;

    // Demo account credentials
    private final String adminUsername = "admin";
    private final String adminPassword = "admin123";

    private final String adviserUsername = "adviser";
    private final String adviserPassword = "adviser123";

    public EnrollmentSystem() {
        loadData();
    }

    // Start the application
    public void start() {
        System.out.println("==========================================");
        System.out.println("       STUDENT ONLINE ENROLLMENT");
        System.out.println("       SORSOGON STATE UNIVERSITY");
        System.out.println("             BULAN CAMPUS");
        System.out.println("==========================================");

        while (running) {
            System.out.println("\n============== MAIN MENU ==============");
            System.out.println("[1] Student Login");
            System.out.println("[2] Academic Adviser Login");
            System.out.println("[3] Administrator Login");
            System.out.println("[4] Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    studentLogin();
                    break;

                case 2:
                    adviserLogin();
                    break;

                case 3:
                    administratorLogin();
                    break;

                case 4:
                    running = false;
                    System.out.println("\nThank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Load sample data
    private void loadData() {

        // Sample students
        Student student1 = new Student(
                "S1001",
                "Juan Dela Cruz",
                2
        );

        Student student2 = new Student(
                "S1002",
                "Maria Santos",
                2
        );

        student1.setClassification("Regular");
        student2.setClassification("Irregular");

        students.add(student1);
        students.add(student2);

        // Sample class schedules
        ClassSchedule schedule1 = new ClassSchedule(
                "BSIT-2A",
                "MONDAY,WEDNESDAY",
                "08:00",
                "09:30"
        );

        ClassSchedule schedule2 = new ClassSchedule(
                "BSIT-2A",
                "TUESDAY,THURSDAY",
                "09:30",
                "11:00"
        );

        ClassSchedule schedule3 = new ClassSchedule(
                "BSIT-2B",
                "MONDAY,WEDNESDAY",
                "10:00",
                "11:30"
        );

        // Sample subjects
        subjects.add(new Subject(
                "IT201",
                "Object-Oriented Programming",
                "2",
                3,
                schedule1
        ));

        subjects.add(new Subject(
                "IT202",
                "Data Structures and Algorithms",
                "2",
                3,
                schedule2
        ));

        subjects.add(new Subject(
                "IT203",
                "Networking 2",
                "2",
                3,
                schedule3
        ));

        // Sample blocks
        blocks.add(new Block("BSIT-2A", "2"));
        blocks.add(new Block("BSIT-2B", "2"));

        // Sample enrollment schedule
        LocalDateTime startDate = LocalDateTime.now().minusDays(1);
        LocalDateTime endDate = LocalDateTime.now().plusDays(30);

        schedule.setSchedule(
                "2",
                startDate,
                endDate
        );
    }

    // Student login
    private void studentLogin() {

        System.out.println("\n========== STUDENT LOGIN ==========");

        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        Student student = login(id, password);

        if (student == null) {
            System.out.println("Invalid student ID or password.");
            return;
        }

        System.out.println("\nLogin successful!");
        System.out.println("Welcome, " + student.getName() + "!");

        studentMenu(student);
    }

    // Find and authenticate student
    private Student login(String id, String password) {

        for (Student student : students) {

            if (student.getStudentId().equalsIgnoreCase(id)
                    && password.equals("1234")) {

                return student;
            }
        }

        return null;
    }

    // Student menu
    private void studentMenu(Student student) {

        boolean loggedIn = true;

        while (loggedIn) {

            System.out.println("\n========== STUDENT DASHBOARD ==========");
            System.out.println("Student: " + student.getName());
            System.out.println("Student ID: " + student.getStudentId());

            System.out.println("\n[1] View Student Information");
            System.out.println("[2] View Available Subjects");
            System.out.println("[3] Select Subjects");
            System.out.println("[4] Select Block");
            System.out.println("[5] View Enrollment Schedule");
            System.out.println("[6] Request Adviser Approval");
            System.out.println("[7] Confirm Enrollment");
            System.out.println("[8] View Enrollment Status");
            System.out.println("[9] Logout");

            System.out.print("Enter your choice: ");
            int choice = readInt();

            switch (choice) {

                case 1:
                    student.displayStudentInfo();
                    break;

                case 2:
                    showSubjects(student);
                    break;

                case 3:
                    manageSubjects(student);
                    break;

                case 4:
                    chooseBlock(student);
                    break;

                case 5:
                    schedule.displaySchedule(
                            String.valueOf(student.getYearLevel())
                    );
                    break;

                case 6:
                    requestAdviserApproval(student);
                    break;

                case 7:
                    confirmEnrollment(student);
                    break;

                case 8:
                    student.getEnrollment().displayStatus();
                    break;

                case 9:
                    loggedIn = false;
                    System.out.println("You have logged out.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Display available subjects
    public void showSubjects(Student student) {

        System.out.println("\n========== AVAILABLE SUBJECTS ==========");

        for (Subject subject : subjects) {

            if (subject.getYearLevel().equals(
                    String.valueOf(student.getYearLevel()))) {

                System.out.println("\nSubject Code: " + subject.getCode());
                System.out.println("Subject Name: " + subject.getName());
                System.out.println("----------------------------------------");
            }
        }
    }

    // Select subjects
    private void manageSubjects(Student student) {

        boolean selecting = true;

        while (selecting) {

            System.out.println("\n========== SUBJECT SELECTION ==========");
            System.out.println("[1] Add Subject");
            System.out.println("[2] Finish Selection");

            System.out.print("Enter your choice: ");
            int choice = readInt();

            switch (choice) {

                case 1:
                    showSubjects(student);

                    System.out.print("\nEnter subject code: ");
                    String code = scanner.nextLine().trim();

                    Subject selectedSubject = findSubject(code);

                    if (selectedSubject == null) {
                        System.out.println("Subject not found.");
                    } else {
                        student.getSubjectSelection()
                                .addSubject(selectedSubject);

                        System.out.println(
                                "Subject selection request processed."
                        );
                    }
                    break;

                case 2:
                    selecting = false;
                    System.out.println("Subject selection finished.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Find subject by code
    public Subject findSubject(String code) {

        for (Subject subject : subjects) {

            if (subject.getCode().equalsIgnoreCase(code)) {
                return subject;
            }
        }

        return null;
    }

    // Select a block
    private void chooseBlock(Student student) {

        System.out.println("\n========== AVAILABLE BLOCKS ==========");

        for (int i = 0; i < blocks.size(); i++) {
            System.out.println(
                    "[" + (i + 1) + "] " + getBlockName(i)
            );
        }

        System.out.print("Choose a block: ");
        int choice = readInt();

        if (choice < 1 || choice > blocks.size()) {
            System.out.println("Invalid block selection.");
            return;
        }

        Block selectedBlock = blocks.get(choice - 1);

        student.setSelectedBlock(selectedBlock);

        System.out.println(
                "Selected block: " + getBlockName(choice - 1)
        );
    }

    // Display block name
    private String getBlockName(int index) {

        String[] blockNames = {
            "BSIT-2A",
            "BSIT-2B"
        };

        if (index >= 0 && index < blockNames.length) {
            return blockNames[index];
        }

        return "Unknown Block";
    }

    // Adviser approval request
    private void requestAdviserApproval(Student student) {

        if (student.getClassification().equalsIgnoreCase("Regular")) {
            System.out.println(
                    "Regular students do not require special adviser approval."
            );
            return;
        }

        System.out.println("\nRequesting academic adviser approval...");

        adviser.approveSelection(student);

        System.out.println("Adviser approval request processed.");
    }

    // Confirm enrollment
    public void confirmEnrollment(Student student) {

        System.out.println("\n========== ENROLLMENT CONFIRMATION ==========");

        if (!schedule.isOpen(
                String.valueOf(student.getYearLevel()))) {

            System.out.println("Enrollment is currently closed.");
            return;
        }

        if (student.getSelectedBlock() == null) {
            System.out.println("Please select a block first.");
            return;
        }

        if (student.getClassification().equalsIgnoreCase("Irregular")
                && !student.isAdviserApproved()) {

            System.out.println(
                    "Your enrollment is waiting for adviser approval."
            );
            return;
        }

        student.getEnrollment().confirmEnrollment(student);
    }

    // Academic adviser login
    private void adviserLogin() {

        System.out.println("\n========== ADVISER LOGIN ==========");

        System.out.print("Username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        if (username.equals(adviserUsername)
                && password.equals(adviserPassword)) {

            System.out.println("Adviser login successful!");
            adviserMenu();

        } else {
            System.out.println("Invalid adviser credentials.");
        }
    }

    // Adviser menu
    private void adviserMenu() {

        boolean loggedIn = true;

        while (loggedIn) {

            System.out.println("\n========== ACADEMIC ADVISER ==========");
            System.out.println("[1] View Students");
            System.out.println("[2] Review Irregular Students");
            System.out.println("[3] Approve Student Selection");
            System.out.println("[4] Logout");

            System.out.print("Enter your choice: ");
            int choice = readInt();

            switch (choice) {

                case 1:
                    displayAllStudents();
                    break;

                case 2:
                    adviser.viewIrregularStudents(students);
                    break;

                case 3:
                    approveStudent();
                    break;

                case 4:
                    loggedIn = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Approve a student
    private void approveStudent() {

        System.out.print("\nEnter Student ID: ");
        String id = scanner.nextLine().trim();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        adviser.approveSelection(student);

        System.out.println("Approval process completed.");
    }

    // Administrator login
    private void administratorLogin() {

        System.out.println("\n========== ADMINISTRATOR LOGIN ==========");

        System.out.print("Username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        if (username.equals(adminUsername)
                && password.equals(adminPassword)) {

            System.out.println("Administrator login successful!");
            administratorMenu();

        } else {
            System.out.println("Invalid administrator credentials.");
        }
    }

    // Administrator menu
    private void administratorMenu() {

        boolean loggedIn = true;

        while (loggedIn) {

            System.out.println("\n========== ADMINISTRATOR DASHBOARD ==========");
            System.out.println("[1] View All Students");
            System.out.println("[2] Verify Student Requirements");
            System.out.println("[3] View Enrollment Schedule");
            System.out.println("[4] Logout");

            System.out.print("Enter your choice: ");
            int choice = readInt();

            switch (choice) {

                case 1:
                    admin.viewStudents(students);
                    break;

                case 2:
                    verifyStudentRequirements();
                    break;

                case 3:
                    System.out.print("Enter year level: ");
                    String year = scanner.nextLine().trim();

                    schedule.displaySchedule(year);
                    break;

                case 4:
                    loggedIn = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Verify student requirements
    private void verifyStudentRequirements() {

        System.out.print("\nEnter Student ID: ");
        String id = scanner.nextLine().trim();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        admin.verifyRequirements(student);

        System.out.println("Requirements verification process completed.");
    }

    // Find student
    private Student findStudent(String id) {

        for (Student student : students) {

            if (student.getStudentId().equalsIgnoreCase(id)) {
                return student;
            }
        }

        return null;
    }

    // Display all students
    private void displayAllStudents() {

        System.out.println("\n========== STUDENT RECORDS ==========");

        for (Student student : students) {
            student.displayStudentInfo();
        }
    }

    // Read integer safely
    private int readInt() {

        try {
            int number = Integer.parseInt(scanner.nextLine().trim());
            return number;

        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
