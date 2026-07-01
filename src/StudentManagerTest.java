import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.File;

public class StudentManagerTest {
    public static void main(String[] args) {
        System.out.println("Running automated tests...");
        int passed = 0;
        int failed = 0;

        // Test adding a basic student and searching for it
        try {
            StudentManager manager = new StudentManager();
            Student s1 = new Student(1, "Alice", 3.8, "CS");
            boolean added = manager.addStudent(s1);
            Student found = manager.searchStudent(1);
            if (added && found != null && found.getName().equals("Alice")) {
                System.out.println("Test 1 (Add/Search) - PASSED");
                passed++;
            } else {
                System.out.println("Test 1 (Add/Search) - FAILED");
                failed++;
            }
        } catch (Exception e) {
            System.out.println("Test 1 failed with exception: " + e.getMessage());
            failed++;
        }

        // Test preventing adding duplicate ID
        try {
            StudentManager manager = new StudentManager();
            manager.addStudent(new Student(2, "Bob", 3.0, "EE"));
            boolean addedDuplicate = manager.addStudent(new Student(2, "Charlie", 3.5, "Math"));
            if (!addedDuplicate) {
                System.out.println("Test 2 (Duplicate ID Protection) - PASSED");
                passed++;
            } else {
                System.out.println("Test 2 (Duplicate ID Protection) - FAILED");
                failed++;
            }
        } catch (Exception e) {
            System.out.println("Test 2 failed with exception: " + e.getMessage());
            failed++;
        }

        // Test updating student info
        try {
            StudentManager manager = new StudentManager();
            manager.addStudent(new Student(3, "Dylan", 2.5, "Bio"));
            boolean updated = manager.updateStudent(3, "Dylan Revised", 3.1, "Chem");
            Student updatedStudent = manager.searchStudent(3);
            if (updated && updatedStudent != null && updatedStudent.getName().equals("Dylan Revised")
                    && updatedStudent.getGpa() == 3.1 && updatedStudent.getCourse().equals("Chem")) {
                System.out.println("Test 3 (Update) - PASSED");
                passed++;
            } else {
                System.out.println("Test 3 (Update) - FAILED");
                failed++;
            }
        } catch (Exception e) {
            System.out.println("Test 3 failed with exception: " + e.getMessage());
            failed++;
        }

        // Test deleting student record
        try {
            StudentManager manager = new StudentManager();
            manager.addStudent(new Student(4, "Ellie", 3.9, "Phys"));
            boolean deleted = manager.deleteStudent(4);
            Student found = manager.searchStudent(4);
            if (deleted && found == null) {
                System.out.println("Test 4 (Delete) - PASSED");
                passed++;
            } else {
                System.out.println("Test 4 (Delete) - FAILED");
                failed++;
            }
        } catch (Exception e) {
            System.out.println("Test 4 failed with exception: " + e.getMessage());
            failed++;
        }

        // Test exception recovery on loading file with corrupt line
        String testFilename = "test_students_loading.txt";
        try {
            try (PrintWriter writer = new PrintWriter(new FileWriter(testFilename))) {
                writer.println("10,Valid A,3.5,CS");
                writer.println("CORRUPT_LINE_HERE,TEST");
                writer.println("11,Valid B,3.9,Physics");
            }

            StudentManager manager = new StudentManager();
            manager.loadFromDisk(testFilename);

            Student sA = manager.searchStudent(10);
            Student sB = manager.searchStudent(11);

            // Clean up test file path
            new File(testFilename).delete();

            if (sA != null && sB != null && sA.getName().equals("Valid A") && sB.getName().equals("Valid B")) {
                System.out.println("Test 5 (IO Load & Parse Robustness) - PASSED");
                passed++;
            } else {
                System.out.println("Test 5 (IO Load & Parse Robustness) - FAILED");
                failed++;
            }
        } catch (Exception e) {
            System.out.println("Test 5 failed with exception: " + e.getMessage());
            failed++;
            new File(testFilename).delete();
        }

        System.out.println("\nFinished. Passed: " + passed + ", Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        } else {
            System.exit(0);
        }
    }
}
