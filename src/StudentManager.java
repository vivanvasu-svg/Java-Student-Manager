import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students;

    public StudentManager() {
        this.students = new ArrayList<>();
    }

    public boolean addStudent(Student student) {
        if (searchStudent(student.getId()) != null) {
            return false;
        }
        students.add(student);
        return true;
    }

    public Student searchStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public boolean updateStudent(int id, String name, double gpa, String course) {
        Student student = searchStudent(id);
        if (student == null) {
            return false;
        }
        if (name != null && !name.trim().isEmpty()) {
            student.setName(name);
        }
        student.setGpa(gpa);
        if (course != null && !course.trim().isEmpty()) {
            student.setCourse(course);
        }
        return true;
    }

    public boolean deleteStudent(int id) {
        Student student = searchStudent(id);
        if (student == null) {
            return false;
        }
        students.remove(student);
        return true;
    }

    public void listStudents() {
        if (students.isEmpty()) {
            System.out.println("\nNo student records found.");
            return;
        }

        System.out.println("\n--------------------------------------------------------------");
        System.out.printf("%-6s %-25s %-6s %-20s\n", "ID", "Name", "GPA", "Course");
        System.out.println("--------------------------------------------------------------");

        for (Student student : students) {
            System.out.printf("%-6d %-25s %-6.2f %-20s\n",
                    student.getId(),
                    student.getName(),
                    student.getGpa(),
                    student.getCourse());
        }
        System.out.println("--------------------------------------------------------------");
    }

    public void saveToDisk(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Student student : students) {
                writer.println(student.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving details: " + e.getMessage());
        }
    }

    public void loadFromDisk(String filename) {
        students.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    try {
                        int id = Integer.parseInt(parts[0].trim());
                        String name = parts[1].trim();
                        double gpa = Double.parseDouble(parts[2].trim());
                        String course = parts[3].trim();
                        students.add(new Student(id, name, gpa, course));
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping malformed record (number format error): " + line.trim());
                    }
                } else {
                    System.out.println("Skipping malformed record (incorrect field count): " + line.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading details from file: " + e.getMessage());
        }
    }
}
