package Assignment_01;

public class StudentGradesManagementSystem {

    // =========================
    // Variables
    // =========================
    private int[] studentIDs;
    private String[] studentNames;
    private double[] studentGrades;

    private ArrayBag<Double> gradesBag;
    private int size;

    // =========================
    // Constructor
    // =========================
    public StudentGradesManagementSystem(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException("Invalid Capacity");
        }

        studentIDs = new int[capacity];
        studentNames = new String[capacity];
        studentGrades = new double[capacity];

        gradesBag = new ArrayBag<>(capacity);
        size = 0;
    }

    // =========================
    // Add Student
    // =========================
    public boolean addStudent(int id, String name, double grade) {

        if (id <= 0 || name == null || name.isBlank()
                || !Double.isFinite(grade)
                || grade < 0 || grade > 100) {
            return false;
        }

        if (size == studentIDs.length) {
            return false;
        }

        if (searchStudent(id) != -1) {
            return false;
        }

        if (!gradesBag.add(grade)) {
            return false;
        }

        studentIDs[size] = id;
        studentNames[size] = name;
        studentGrades[size] = grade;

        size++;

        return true;
    }

    // =========================
    // Search Student By ID
    // =========================
    public int searchStudent(int id) {

        for (int i = 0; i < size; i++) {

            if (studentIDs[i] == id) {
                return i;
            }
        }

        return -1;
    }

    // =========================
    // Remove Student By ID
    // =========================
    public boolean removeStudent(int id) {

        int index = searchStudent(id);

        if (index == -1) {
            return false;
        }

        double grade = studentGrades[index];

        if (!gradesBag.remove(grade)) {
            return false;
        }

        for (int i = index; i < size - 1; i++) {

            studentIDs[i] = studentIDs[i + 1];
            studentNames[i] = studentNames[i + 1];
            studentGrades[i] = studentGrades[i + 1];
        }

        size--;

        studentIDs[size] = 0;
        studentNames[size] = null;
        studentGrades[size] = 0;

        return true;
    }

    // =========================
    // Get Student Data
    // =========================
    private void checkIndex(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Invalid Student Index: " + index);
        }
    }

    public int getStudentId(int index) {
        checkIndex(index);
        return studentIDs[index];
    }

    public String getStudentName(int index) {
        checkIndex(index);
        return studentNames[index];
    }

    public double getStudentGrade(int index) {
        checkIndex(index);
        return studentGrades[index];
    }

    // =========================
    // Display Students
    // =========================
    public void displayStudents() {

        if (size == 0) {
            System.out.println("No Students Found.");
            return;
        }

        System.out.printf("%-10s %-15s %-10s%n",
                "ID", "Name", "Grade");

        System.out.println("------------------------------------");

        for (int i = 0; i < size; i++) {

            System.out.printf("%-10d %-15s %-10.2f%n",
                    getStudentId(i),
                    getStudentName(i),
                    getStudentGrade(i));
        }
    }

    // =========================
    // Total Students
    // =========================
    public int totalStudents() {
        return size;
    }

    // =========================
    // Average Grade
    // =========================
    public double averageGrade() {

        if (size == 0) {
            return Double.NaN;
        }

        double sum = 0;

        for (int i = 0; i < size; i++) {
            sum += studentGrades[i];
        }

        return sum / size;
    }

    // =========================
    // Highest Grade
    // =========================
    public double highestGrade() {

        if (size == 0) {
            return Double.NaN;
        }

        double highest = studentGrades[0];

        for (int i = 1; i < size; i++) {

            if (studentGrades[i] > highest) {
                highest = studentGrades[i];
            }
        }

        return highest;
    }

    // =========================
    // Lowest Grade
    // =========================
    public double lowestGrade() {

        if (size == 0) {
            return Double.NaN;
        }

        double lowest = studentGrades[0];

        for (int i = 1; i < size; i++) {

            if (studentGrades[i] < lowest) {
                lowest = studentGrades[i];
            }
        }

        return lowest;
    }

    // =========================
    // Grade Categories - 2D Array
    // =========================
    public int[][] calculateGradeCategories() {

        int[][] categories = {
            {0, 0},
            {60, 0},
            {70, 0},
            {80, 0},
            {90, 0}
        };

        for (int i = 0; i < size; i++) {

            for (int j = categories.length - 1; j >= 0; j--) {

                if (studentGrades[i] >= categories[j][0]) {
                    categories[j][1]++;
                    break;
                }
            }
        }

        return categories;
    }

    public String[] getCategoryNames() {

        return new String[]{
            "Fail",
            "Pass",
            "Good",
            "Very Good",
            "Excellent"
        };
    }

    // =========================
    // ArrayBag Operations
    // =========================
    public boolean gradeExists(double grade) {
        return gradesBag.contains(grade);
    }

    public int gradeFrequency(double grade) {
        return gradesBag.frequencyOf(grade);
    }

    // =========================
    // Display Statistics
    // =========================
    public void displayStatistics() {

        System.out.println("----- Statistics -----");

        System.out.println("Total Students: " + totalStudents());

        if (size == 0) {
            System.out.println("No Grades Available.");
            return;
        }

        System.out.printf("Average Grade: %.2f%n", averageGrade());

        System.out.println("Highest Grade: " + highestGrade());
        System.out.println("Lowest Grade: " + lowestGrade());

        int[][] categories = calculateGradeCategories();
        String[] categoryNames = getCategoryNames();

        System.out.println("----- Grade Categories -----");

        for (int i = 0; i < categories.length; i++) {

            System.out.println(
                    categoryNames[i] + ": " + categories[i][1]);
        }
    }

    // =========================
    // Main Method
    // =========================
    public static void main(String[] args) {

        testStudentManagement();

        testEmptySystem();

        testArrayBag();
    }

    // =========================
    // Test 1: Student Management
    // =========================
    private static void testStudentManagement() {

        System.out.println("\n===== STUDENT MANAGEMENT TEST =====");

        StudentGradesManagementSystem system
                = new StudentGradesManagementSystem(12);

        // Add First 10 Students
        system.addStudent(101, "Ahmed", 55);
        system.addStudent(102, "Mona", 67);
        system.addStudent(103, "Ali", 72);
        system.addStudent(104, "Sara", 88);
        system.addStudent(105, "Omar", 95);
        system.addStudent(106, "Nour", 90);
        system.addStudent(107, "Huda", 95);
        system.addStudent(108, "Yousef", 61);
        system.addStudent(109, "Lina", 79);
        system.addStudent(110, "Khaled", 82);

        // Validation Tests
        System.out.println("\n----- Validation Tests -----");

        System.out.println("Duplicate ID: "
                + system.addStudent(101, "Test", 75));

        System.out.println("Empty Name: "
                + system.addStudent(113, "", 80));

        System.out.println("Negative Grade: "
                + system.addStudent(114, "Test", -5));

        System.out.println("Grade Above 100: "
                + system.addStudent(115, "Test", 110));

        System.out.println("Invalid ID: "
                + system.addStudent(-1, "Test", 70));

        System.out.println("Total Students: "
                + system.totalStudents());

        // Add Remaining Students
        system.addStudent(111, "Rana", 48);
        system.addStudent(112, "Adam", 100);

        // Display All Students
        System.out.println("\n----- All Students -----");
        system.displayStudents();

        // Initial Statistics
        System.out.println("\n----- Initial Statistics -----");
        system.displayStatistics();

        // Search Tests
        System.out.println("\n----- Search Tests -----");

        System.out.println("Search 103: "
                + system.searchStudent(103));

        System.out.println("Search 999: "
                + system.searchStudent(999));

        // Grade Operations
        System.out.println("\n----- Grade Tests -----");

        System.out.println("Contains 95: "
                + system.gradeExists(95));

        System.out.println("Frequency of 95: "
                + system.gradeFrequency(95));

        // Remove Existing Student
        System.out.println("\n----- Remove Student -----");

        System.out.println("Remove 107: "
                + system.removeStudent(107));

        System.out.println("Total Students: "
                + system.totalStudents());

        System.out.println("Frequency of 95: "
                + system.gradeFrequency(95));

        System.out.println("Search 107: "
                + system.searchStudent(107));

        // Remove Nonexistent Student
        System.out.println("\n----- Remove Nonexistent -----");

        System.out.println("Remove 999: "
                + system.removeStudent(999));

        // Full Capacity Test
        System.out.println("\n----- Full Capacity Test -----");

        System.out.println("Add 120: "
                + system.addStudent(120, "Yousef2", 77));

        System.out.println("Add 121: "
                + system.addStudent(121, "Mahmoud", 85));

        System.out.println("Total Students: "
                + system.totalStudents());

        // Grade Categories Update
        System.out.println("\n----- Categories Before Changes -----");
        system.displayStatistics();

        System.out.println("\n----- Remove 120 -----");
        system.removeStudent(120);
        system.displayStatistics();

        System.out.println("\n----- Add 122 -----");
        system.addStudent(122, "Hamza", 93);
        system.displayStatistics();

        // Final Students
        System.out.println("\n----- Final Students -----");
        system.displayStudents();
    }

    

    // =========================
    // Test 2: Empty System
    // =========================
    private static void testEmptySystem() {

        System.out.println("\n===== EMPTY SYSTEM TEST =====");

        StudentGradesManagementSystem emptySystem
                = new StudentGradesManagementSystem(3);

        emptySystem.displayStudents();
        emptySystem.displayStatistics();

        System.out.println("Search 101: "
                + emptySystem.searchStudent(101));

        System.out.println("Remove 101: "
                + emptySystem.removeStudent(101));

        System.out.println("Contains 90: "
                + emptySystem.gradeExists(90));

        System.out.println("Frequency of 90: "
                + emptySystem.gradeFrequency(90));
    }

    // =========================
    // Test 3: ArrayBag
    // =========================
    private static void testArrayBag() {

        System.out.println("\n===== ARRAYBAG TEST =====");

        ArrayBag<Double> bag = new ArrayBag<>(3);

        System.out.println("Initially Empty: " + bag.isEmpty());

        System.out.println("Add 90: " + bag.add(90.0));
        System.out.println("Add 85: " + bag.add(85.0));
        System.out.println("Add 90 Again: " + bag.add(90.0));

        System.out.println("Size: " + bag.size());

        System.out.println("Contains 90: "
                + bag.contains(90.0));

        System.out.println("Frequency of 90: "
                + bag.frequencyOf(90.0));

        System.out.println("Is Full: " + bag.isFull());

        System.out.println("Add When Full: "
                + bag.add(70.0));

        System.out.println("Remove 90: "
                + bag.remove(90.0));

        System.out.println("Frequency After Remove: "
                + bag.frequencyOf(90.0));

        System.out.println("Remove 100: "
                + bag.remove(100.0));

        bag.remove(90.0);
        bag.remove(85.0);

        System.out.println("Finally Empty: "
                + bag.isEmpty());

        System.out.println("Remove From Empty: "
                + bag.remove(90.0));
    }
}

