package org.example;

import java.util.*;
import java.time.*;

/**
 * UniversityManagementSystem - A God Class example
 * This class has too many responsibilities, violating Single Responsibility Principle
 * It manages students, courses, faculty, grades, schedules, finance, facilities, and more
 */
public class UniversityManagementSystem {

    // Student Management
    private Map<String, Student> students = new HashMap<>();
    private Map<String, List<String>> studentCourses = new HashMap<>();
    private Map<String, Map<String, String>> studentGrades = new HashMap<>();

    // Faculty Management
    private Map<String, Faculty> faculty = new HashMap<>();
    private Map<String, List<String>> facultySchedule = new HashMap<>();

    // Course Management
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Integer> courseEnrollment = new HashMap<>();
    private Map<String, String> courseRooms = new HashMap<>();

    // Financial Management
    private Map<String, Double> tuitionFees = new HashMap<>();
    private Map<String, List<Payment>> studentPayments = new HashMap<>();
    private Map<String, Double> facultySalaries = new HashMap<>();
    private double universityBudget = 10000000.0;

    // Library Management
    private Map<String, Book> library = new HashMap<>();
    private Map<String, List<String>> borrowedBooks = new HashMap<>();

    // Facility Management
    private Map<String, Classroom> classrooms = new HashMap<>();
    private Map<String, String> roomBookings = new HashMap<>();

    // Notification system
    private String emailServer = "smtp.university.edu";
    private String smsGateway = "sms.provider.com";

    // Database
    private String dbConnection = "jdbc:mysql://localhost:3306/university";

    // STUDENT MANAGEMENT METHODS
    public void enrollStudent(String id, String name, String email, String major, String year) {
        Student s = new Student();
        s.id = id;
        s.name = name;
        s.email = email;
        s.major = major;
        s.year = year;
        s.enrollmentDate = LocalDate.now();
        s.status = "ACTIVE";

        students.put(id, s);
        studentCourses.put(id, new ArrayList<>());
        studentGrades.put(id, new HashMap<>());

        // Set tuition fee based on year
        double fee = calculateTuitionFee(year, major);
        tuitionFees.put(id, fee);

        logToDatabase("Student enrolled: " + id);
        sendEmail(email, "Welcome to University", "You have been successfully enrolled.");
        sendSMS(s.phone, "Welcome! Your student ID is: " + id);
    }

    public void updateStudentMajor(String studentId, String newMajor) {
        Student s = students.get(studentId);
        if (s != null) {
            s.major = newMajor;
            tuitionFees.put(studentId, calculateTuitionFee(s.year, newMajor));
            logToDatabase("Major updated for student: " + studentId);
        }
    }

    public void suspendStudent(String studentId, String reason) {
        Student s = students.get(studentId);
        if (s != null) {
            s.status = "SUSPENDED";
            s.suspensionReason = reason;
            sendEmail(s.email, "Account Suspended", "Your account has been suspended: " + reason);
            logToDatabase("Student suspended: " + studentId);
        }
    }

    public double calculateGPA(String studentId) {
        Map<String, String> grades = studentGrades.get(studentId);
        if (grades == null || grades.isEmpty()) return 0.0;

        double total = 0;
        int count = 0;
        for (String grade : grades.values()) {
            total += convertGradeToPoints(grade);
            count++;
        }
        return count > 0 ? total / count : 0.0;
    }

    // COURSE MANAGEMENT METHODS
    public void createCourse(String id, String name, String department, int credits, int maxStudents) {
        Course c = new Course();
        c.id = id;
        c.name = name;
        c.department = department;
        c.credits = credits;
        c.maxStudents = maxStudents;
        c.semester = "Fall 2024";

        courses.put(id, c);
        courseEnrollment.put(id, 0);
        logToDatabase("Course created: " + id);
    }

    public boolean registerStudentForCourse(String studentId, String courseId) {
        if (!students.containsKey(studentId) || !courses.containsKey(courseId)) {
            return false;
        }

        Course c = courses.get(courseId);
        int enrolled = courseEnrollment.get(courseId);

        if (enrolled >= c.maxStudents) {
            sendEmail(students.get(studentId).email, "Course Full", "Sorry, " + c.name + " is full.");
            return false;
        }

        if (!checkPrerequisites(studentId, courseId)) {
            return false;
        }

        studentCourses.get(studentId).add(courseId);
        courseEnrollment.put(courseId, enrolled + 1);

        logToDatabase("Student " + studentId + " registered for " + courseId);
        sendEmail(students.get(studentId).email, "Course Registration", "You are registered for " + c.name);

        return true;
    }

    public void dropCourse(String studentId, String courseId) {
        List<String> courses = studentCourses.get(studentId);
        if (courses != null && courses.contains(courseId)) {
            courses.remove(courseId);
            courseEnrollment.put(courseId, courseEnrollment.get(courseId) - 1);
            logToDatabase("Student " + studentId + " dropped " + courseId);
        }
    }

    public boolean checkPrerequisites(String studentId, String courseId) {
        // Simplified prerequisite check
        return true;
    }

    // FACULTY MANAGEMENT METHODS
    public void hireFaculty(String id, String name, String email, String department, double salary) {
        Faculty f = new Faculty();
        f.id = id;
        f.name = name;
        f.email = email;
        f.department = department;
        f.hireDate = LocalDate.now();
        f.status = "ACTIVE";

        faculty.put(id, f);
        facultySalaries.put(id, salary);
        facultySchedule.put(id, new ArrayList<>());

        universityBudget -= salary;

        logToDatabase("Faculty hired: " + id);
        sendEmail(email, "Welcome Faculty", "Welcome to the university!");
    }

    public void assignCourseToFaculty(String facultyId, String courseId) {
        if (faculty.containsKey(facultyId) && courses.containsKey(courseId)) {
            courses.get(courseId).instructorId = facultyId;
            facultySchedule.get(facultyId).add(courseId);
            logToDatabase("Course " + courseId + " assigned to faculty " + facultyId);
        }
    }

    public void raiseFacultySalary(String facultyId, double increasePercent) {
        Double currentSalary = facultySalaries.get(facultyId);
        if (currentSalary != null) {
            double newSalary = currentSalary * (1 + increasePercent / 100);
            facultySalaries.put(facultyId, newSalary);
            universityBudget -= (newSalary - currentSalary);
            logToDatabase("Salary increased for faculty: " + facultyId);
        }
    }

    // GRADING METHODS
    public void assignGrade(String studentId, String courseId, String grade) {
        if (students.containsKey(studentId) && courses.containsKey(courseId)) {
            studentGrades.get(studentId).put(courseId, grade);

            double gpa = calculateGPA(studentId);
            Student s = students.get(studentId);

            logToDatabase("Grade assigned: " + studentId + " - " + courseId + " - " + grade);
            sendEmail(s.email, "Grade Posted", "Your grade for " + courseId + " is " + grade);

            if (gpa < 2.0) {
                sendEmail(s.email, "Academic Warning", "Your GPA is below 2.0. Please meet with your advisor.");
            }
        }
    }

    public double convertGradeToPoints(String grade) {
        switch (grade) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            default: return 0.0;
        }
    }

    // FINANCIAL METHODS
    public double calculateTuitionFee(String year, String major) {
        double baseFee = 15000.0;
        if (major.equals("Engineering") || major.equals("Medicine")) {
            baseFee *= 1.5;
        }
        return baseFee;
    }

    public void processPayment(String studentId, double amount, String method) {
        Payment p = new Payment();
        p.studentId = studentId;
        p.amount = amount;
        p.date = LocalDateTime.now();
        p.method = method;

        studentPayments.computeIfAbsent(studentId, k -> new ArrayList<>()).add(p);
        universityBudget += amount;

        double remaining = tuitionFees.get(studentId) - getTotalPaid(studentId);

        logToDatabase("Payment processed for student: " + studentId);
        sendEmail(students.get(studentId).email, "Payment Received",
                "Payment of $" + amount + " received. Remaining: $" + remaining);
    }

    public double getTotalPaid(String studentId) {
        List<Payment> payments = studentPayments.get(studentId);
        return payments == null ? 0.0 : payments.stream().mapToDouble(p -> p.amount).sum();
    }

    // LIBRARY METHODS
    public void addBookToLibrary(String isbn, String title, String author, String category) {
        Book b = new Book();
        b.isbn = isbn;
        b.title = title;
        b.author = author;
        b.category = category;
        b.available = true;

        library.put(isbn, b);
        logToDatabase("Book added to library: " + isbn);
    }

    public boolean borrowBook(String studentId, String isbn) {
        Book b = library.get(isbn);
        if (b != null && b.available) {
            b.available = false;
            borrowedBooks.computeIfAbsent(studentId, k -> new ArrayList<>()).add(isbn);
            sendEmail(students.get(studentId).email, "Book Borrowed", "You borrowed: " + b.title);
            logToDatabase("Book borrowed: " + isbn + " by student: " + studentId);
            return true;
        }
        return false;
    }

    public void returnBook(String studentId, String isbn) {
        Book b = library.get(isbn);
        if (b != null) {
            b.available = true;
            borrowedBooks.get(studentId).remove(isbn);
            logToDatabase("Book returned: " + isbn);
        }
    }

    // FACILITY MANAGEMENT METHODS
    public void addClassroom(String roomId, int capacity, String building, String equipment) {
        Classroom cr = new Classroom();
        cr.roomId = roomId;
        cr.capacity = capacity;
        cr.building = building;
        cr.equipment = equipment;

        classrooms.put(roomId, cr);
        logToDatabase("Classroom added: " + roomId);
    }

    public boolean bookRoom(String roomId, String courseId, String timeSlot) {
        String key = roomId + "-" + timeSlot;
        if (!roomBookings.containsKey(key)) {
            roomBookings.put(key, courseId);
            courseRooms.put(courseId, roomId);
            return true;
        }
        return false;
    }

    // NOTIFICATION METHODS
    public void sendEmail(String to, String subject, String body) {
        System.out.println("EMAIL to " + to + ": " + subject);
    }

    public void sendSMS(String phone, String message) {
        System.out.println("SMS to " + phone + ": " + message);
    }

    public void sendBulkNotification(String message) {
        for (Student s : students.values()) {
            sendEmail(s.email, "University Announcement", message);
        }
    }

    // DATABASE METHODS
    public void logToDatabase(String message) {
        System.out.println("DB LOG [" + LocalDateTime.now() + "]: " + message);
    }

    // ANALYTICS METHODS
    public Map<String, Integer> getDepartmentEnrollment() {
        Map<String, Integer> enrollment = new HashMap<>();
        for (Student s : students.values()) {
            enrollment.put(s.major, enrollment.getOrDefault(s.major, 0) + 1);
        }
        return enrollment;
    }

    public double getAverageGPA() {
        double total = 0;
        int count = 0;
        for (String studentId : students.keySet()) {
            total += calculateGPA(studentId);
            count++;
        }
        return count > 0 ? total / count : 0.0;
    }

    // INNER CLASSES
    class Student {
        String id, name, email, major, year, status, phone, suspensionReason;
        LocalDate enrollmentDate;
    }

    class Faculty {
        String id, name, email, department, status;
        LocalDate hireDate;
    }

    class Course {
        String id, name, department, semester, instructorId;
        int credits, maxStudents;
    }

    class Payment {
        String studentId, method;
        double amount;
        LocalDateTime date;
    }

    class Book {
        String isbn, title, author, category;
        boolean available;
    }

    class Classroom {
        String roomId, building, equipment;
        int capacity;
    }
}