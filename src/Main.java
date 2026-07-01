import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.loadFromDisk(FILE_NAME);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== STUDENT MANAGER ===");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. List All Students");
            System.out.println("6. Save & Exit");
            System.out.print("Select an option: ");

            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                continue;
            }

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            if (choice == 6) {
                manager.saveToDisk(FILE_NAME);
                System.out.println("Data saved to " + FILE_NAME + ". Goodbye!");
                break;
            }

            switch (choice) {
                case 1:
                    handleAddStudent(manager, scanner);
                    break;
                case 2:
                    handleUpdateStudent(manager, scanner);
                    break;
                case 3:
                    handleSearchStudent(manager, scanner);
                    break;
                case 4:
                    handleDeleteStudent(manager, scanner);
                    break;
                case 5:
                    manager.listStudents();
                    break;
                default:
                    System.out.println("Unknown option. Please try again.");
            }
        }
        scanner.close();
    }

    private static void handleAddStudent(StudentManager manager, Scanner scanner) {
        int id = -1;
        while (true) {
            System.out.print("Enter Student ID: ");
            String idInput = scanner.nextLine().trim();
            try {
                id = Integer.parseInt(idInput);
                if (id <= 0) {
                    System.out.println("ID must be positive.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer for the ID.");
            }
        }

        if (manager.searchStudent(id) != null) {
            System.out.println("Student with ID " + id + " already exists.");
            return;
        }

        String name = "";
        while (name.isEmpty()) {
            System.out.print("Enter Name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be blank.");
            }
        }

        double gpa = -1;
        while (true) {
            System.out.print("Enter GPA (0.0 to 4.0): ");
            String gpaInput = scanner.nextLine().trim();
            try {
                gpa = Double.parseDouble(gpaInput);
                if (gpa < 0.0 || gpa > 4.0) {
                    System.out.println("GPA must be between 0.0 and 4.0.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid decimal number for the GPA.");
            }
        }

        String course = "";
        while (course.isEmpty()) {
            System.out.print("Enter Course: ");
            course = scanner.nextLine().trim();
            if (course.isEmpty()) {
                System.out.println("Course cannot be blank.");
            }
        }

        if (manager.addStudent(new Student(id, name, gpa, course))) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    private static void handleUpdateStudent(StudentManager manager, Scanner scanner) {
        int id = -1;
        System.out.print("Enter Student ID to update: ");
        String idInput = scanner.nextLine().trim();
        try {
            id = Integer.parseInt(idInput);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
            return;
        }

        Student existing = manager.searchStudent(id);
        if (existing == null) {
            System.out.println("No student found with ID " + id);
            return;
        }

        System.out.print("Enter New Name [" + existing.getName() + "]: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            name = existing.getName();
        }

        double gpa = existing.getGpa();
        while (true) {
            System.out.print("Enter New GPA [" + existing.getGpa() + "]: ");
            String gpaInput = scanner.nextLine().trim();
            if (gpaInput.isEmpty()) {
                break;
            }
            try {
                double temp = Double.parseDouble(gpaInput);
                if (temp < 0.0 || temp > 4.0) {
                    System.out.println("GPA must be between 0.0 and 4.0.");
                    continue;
                }
                gpa = temp;
                break;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid decimal number.");
            }
        }

        System.out.print("Enter New Course [" + existing.getCourse() + "]: ");
        String course = scanner.nextLine().trim();
        if (course.isEmpty()) {
            course = existing.getCourse();
        }

        if (manager.updateStudent(id, name, gpa, course)) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    private static void handleSearchStudent(StudentManager manager, Scanner scanner) {
        int id = -1;
        System.out.print("Enter Student ID to search: ");
        String idInput = scanner.nextLine().trim();
        try {
            id = Integer.parseInt(idInput);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
            return;
        }

        Student student = manager.searchStudent(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found.");
        } else {
            System.out.println("\n--- Student Details ---");
            System.out.println("ID: " + student.getId());
            System.out.println("Name: " + student.getName());
            System.out.println("GPA: " + student.getGpa());
            System.out.println("Course: " + student.getCourse());
            System.out.println("-----------------------");
        }
    }

    private static void handleDeleteStudent(StudentManager manager, Scanner scanner) {
        int id = -1;
        System.out.print("Enter Student ID to delete: ");
        String idInput = scanner.nextLine().trim();
        try {
            id = Integer.parseInt(idInput);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
            return;
        }

        if (manager.deleteStudent(id)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }
}
