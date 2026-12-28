
import java.util.*;

class Course {
    String courseCode;
    String title;
    String description;
    int capacity;
    String schedule;
    ArrayList<String> registeredStudents;

    Course(String courseCode, String title, String description,
           int capacity, String schedule) {
        this.courseCode = courseCode;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.schedule = schedule;
        this.registeredStudents = new ArrayList<>();
    }

    int availableSlots() {
        return capacity - registeredStudents.size();
    }

    void displayCourse() {
        System.out.println("\nCourse Code: " + courseCode);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Capacity: " + capacity);
        System.out.println("Schedule: " + schedule);
        System.out.println("Available Slots: " + availableSlots());
    }
}

class Student {
    String studentId;
    String name;
    ArrayList<String> registeredCourses;

    Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.registeredCourses = new ArrayList<>();
    }

    void displayStudent() {
        System.out.println("\nStudent ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println("Registered Courses: " + registeredCourses);
    }
}

public class StudentCourseRegistration {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Course> courses = new ArrayList<>();
    static ArrayList<Student> students = new ArrayList<>();

    static void addCourses() {
        courses.add(new Course("C101", "Java Programming",
                "Learn Java basics and OOP", 3, "Monday 10 AM"));

        courses.add(new Course("C102", "Python Programming",
                "Learn Python programming", 2, "Tuesday 11 AM"));

        courses.add(new Course("C103", "Database Management",
                "Learn SQL and DBMS concepts", 4, "Wednesday 9 AM"));

        courses.add(new Course("C104", "Web Development",
                "Learn HTML, CSS and JavaScript", 3, "Thursday 2 PM"));
    }

    static Student findStudent(String id) {
        for (Student s : students) {
            if (s.studentId.equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    static Course findCourse(String code) {
        for (Course c : courses) {
            if (c.courseCode.equalsIgnoreCase(code)) {
                return c;
            }
        }
        return null;
    }

    static void registerStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        Student student = findStudent(id);

        if (student == null) {
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            student = new Student(id, name);
            students.add(student);
            System.out.println("Student added successfully!");
        }

        viewCourses();

        System.out.print("\nEnter Course Code to Register: ");
        String code = sc.nextLine();

        Course course = findCourse(code);

        if (course == null) {
            System.out.println("Course not found!");
            return;
        }

        if (student.registeredCourses.contains(course.courseCode)) {
            System.out.println("Already registered for this course!");
            return;
        }

        if (course.availableSlots() <= 0) {
            System.out.println("Sorry! Course is full.");
            return;
        }

        student.registeredCourses.add(course.courseCode);
        course.registeredStudents.add(student.studentId);

        System.out.println("Registration successful!");
    }

    static void dropCourse() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("Registered Courses: "
                + student.registeredCourses);

        System.out.print("Enter Course Code to Drop: ");
        String code = sc.nextLine();

        Course course = findCourse(code);

        if (course == null ||
                !student.registeredCourses.contains(code.toUpperCase())) {
            System.out.println("Course registration not found!");
            return;
        }

        student.registeredCourses.remove(course.courseCode);
        course.registeredStudents.remove(student.studentId);

        System.out.println("Course dropped successfully!");
    }

    static void viewCourses() {
        System.out.println("\n===== AVAILABLE COURSES =====");

        for (Course c : courses) {
            c.displayCourse();
        }
    }

    static void viewStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
        } else {
            student.displayStudent();
        }
    }

    public static void main(String[] args) {

        addCourses();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" STUDENT COURSE REGISTRATION ");
            System.out.println("================================");
            System.out.println("1. View Available Courses");
            System.out.println("2. Register for a Course");
            System.out.println("3. Drop a Course");
            System.out.println("4. View Student Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        viewCourses();
                        break;

                    case 2:
                        registerStudent();
                        break;

                    case 3:
                        dropCourse();
                        break;

                    case 4:
                        viewStudent();
                        break;

                    case 5:
                        System.out.println("Thank you for using the system!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                choice = 0;
                System.out.println("Please enter a valid number!");
            }

        } while (choice != 5);

        sc.close();
    }
}
