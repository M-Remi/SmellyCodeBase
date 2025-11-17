package org.example;

import java.io.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * God Class Code Smell Example
 * - Handles user management, billing, analytics, file I/O, reporting, monitoring, and notifications.
 * - Too many responsibilities, too many instance variables, and too many methods.
 * - Centralized control logic that should be distributed across multiple specialized classes.
 */
public class MegaSystemManager {

    // User-related data
    private Map<String, String> userPasswords = new HashMap<>();
    private Map<String, Double> userBalances = new HashMap<>();
    private Map<String, Integer> userLoginAttempts = new HashMap<>();
    private Map<String, Date> userLastLogin = new HashMap<>();

    // System state
    private boolean maintenanceMode = false;
    private double totalRevenue = 0.0;
    private List<String> systemLogs = new ArrayList<>();
    private List<String> notifications = new ArrayList<>();
    private Random random = new Random();

    // Analytics and reporting
    private Map<String, Integer> userActions = new HashMap<>();
    private List<String> reports = new ArrayList<>();

    // File management
    private File dataDirectory = new File("data");
    private File logFile = new File("data/system.log");

    public MegaSystemManager() {
        if (!dataDirectory.exists()) {
            dataDirectory.mkdirs();
        }
        log("System initialized at " + new Date());
    }

    // ====================== USER MANAGEMENT ======================

    public void registerUser(String username, String password) {
        userPasswords.put(username, password);
        userBalances.put(username, 100.0);
        userLoginAttempts.put(username, 0);
        userLastLogin.put(username, null);
        log("User registered: " + username);
    }

    public boolean login(String username, String password) {
        if (maintenanceMode) {
            log("Login attempt denied: system under maintenance");
            return false;
        }
        if (!userPasswords.containsKey(username)) {
            log("Login failed: unknown user " + username);
            return false;
        }
        if (userPasswords.get(username).equals(password)) {
            userLoginAttempts.put(username, 0);
            userLastLogin.put(username, new Date());
            log("Login success for " + username);
            recordAction(username, "login");
            sendNotification(username, "Welcome back, " + username + "!");
            return true;
        } else {
            int attempts = userLoginAttempts.get(username) + 1;
            userLoginAttempts.put(username, attempts);
            log("Login failed for " + username + " (attempt " + attempts + ")");
            if (attempts >= 3) {
                sendNotification(username, "Your account may be locked due to multiple failed attempts.");
            }
            return false;
        }
    }

    public void logout(String username) {
        recordAction(username, "logout");
        log(username + " logged out.");
        sendNotification(username, "You have been logged out successfully.");
    }

    // ====================== BILLING AND PAYMENTS ======================

    public void processPayment(String username, double amount) {
        if (!userBalances.containsKey(username)) {
            log("Payment error: unknown user " + username);
            return;
        }
        double balance = userBalances.get(username);
        if (balance < amount) {
            log("Payment failed for " + username + ": insufficient funds");
            sendNotification(username, "Payment failed: insufficient balance.");
            return;
        }
        userBalances.put(username, balance - amount);
        totalRevenue += amount;
        recordAction(username, "payment");
        log("Payment processed for " + username + ": $" + amount);
        sendNotification(username, "Payment of $" + amount + " was successful!");
    }

    public void addFunds(String username, double amount) {
        if (!userBalances.containsKey(username)) return;
        double newBalance = userBalances.get(username) + amount;
        userBalances.put(username, newBalance);
        recordAction(username, "addFunds");
        log("Funds added to " + username + ": $" + amount);
        sendNotification(username, "Your new balance is $" + newBalance);
    }

    // ====================== ANALYTICS ======================

    public void recordAction(String username, String action) {
        userActions.put(action, userActions.getOrDefault(action, 0) + 1);
        log("Action recorded: " + username + " -> " + action);
    }

    public void generateAnalyticsReport() {
        StringBuilder report = new StringBuilder("=== Analytics Report ===\n");
        for (Map.Entry<String, Integer> entry : userActions.entrySet()) {
            report.append(entry.getKey()).append(": ").append(entry.getValue()).append(" actions\n");
        }
        report.append("Total Revenue: $").append(new DecimalFormat("#.00").format(totalRevenue)).append("\n");
        report.append("Active Users: ").append(userPasswords.size()).append("\n");
        reports.add(report.toString());
        log("Analytics report generated.");
    }

    // ====================== SYSTEM MONITORING ======================

    public void enableMaintenanceMode(boolean enable) {
        maintenanceMode = enable;
        String status = enable ? "enabled" : "disabled";
        log("Maintenance mode " + status);
        broadcast("System maintenance mode " + status);
    }

    public void monitorSystemHealth() {
        log("System health check initiated...");
        try {
            int cpu = random.nextInt(100);
            int memory = random.nextInt(100);
            int disk = random.nextInt(100);
            log("CPU Usage: " + cpu + "%");
            log("Memory Usage: " + memory + "%");
            log("Disk Usage: " + disk + "%");
            if (cpu > 90 || memory > 90 || disk > 90) {
                sendAdminAlert("System overload detected!");
            }
        } catch (Exception e) {
            log("Error during system health check: " + e.getMessage());
        }
    }

    // ====================== FILE I/O AND LOGGING ======================

    public void saveLogsToFile() {
        try (PrintWriter out = new PrintWriter(new FileWriter(logFile, true))) {
            for (String log : systemLogs) {
                out.println(log);
            }
            systemLogs.clear();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadData() {
        try {
            File usersFile = new File(dataDirectory, "users.txt");
            if (!usersFile.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(usersFile));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                userPasswords.put(parts[0], parts[1]);
                userBalances.put(parts[0], Double.parseDouble(parts[2]));
            }
            br.close();
            log("User data loaded successfully.");
        } catch (IOException e) {
            log("Error loading data: " + e.getMessage());
        }
    }

    public void saveData() {
        try {
            File usersFile = new File(dataDirectory, "users.txt");
            PrintWriter pw = new PrintWriter(new FileWriter(usersFile));
            for (String username : userPasswords.keySet()) {
                pw.println(username + "," + userPasswords.get(username) + "," + userBalances.get(username));
            }
            pw.close();
            log("User data saved successfully.");
        } catch (IOException e) {
            log("Error saving data: " + e.getMessage());
        }
    }

    // ====================== REPORT GENERATION ======================

    public void generateFinancialReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== Financial Report ===\n");
        report.append("Generated at: ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())).append("\n");
        report.append("Total Revenue: $").append(totalRevenue).append("\n");
        report.append("User Balances:\n");
        for (Map.Entry<String, Double> entry : userBalances.entrySet()) {
            report.append(" - ").append(entry.getKey()).append(": $").append(entry.getValue()).append("\n");
        }
        reports.add(report.toString());
        log("Financial report generated.");
    }

    public void exportReports() {
        File reportFile = new File(dataDirectory, "reports.txt");
        try (PrintWriter pw = new PrintWriter(new FileWriter(reportFile))) {
            for (String report : reports) {
                pw.println(report);
                pw.println("===================================");
            }
            log("Reports exported successfully.");
        } catch (IOException e) {
            log("Error exporting reports: " + e.getMessage());
        }
    }

    // ====================== NOTIFICATIONS ======================

    private void sendNotification(String username, String message) {
        notifications.add("To " + username + ": " + message);
        log("Notification sent to " + username);
    }

    private void broadcast(String message) {
        for (String user : userPasswords.keySet()) {
            notifications.add("Broadcast to " + user + ": " + message);
        }
        log("Broadcast message: " + message);
    }

    private void sendAdminAlert(String message) {
        notifications.add("ADMIN ALERT: " + message);
        log("Admin alert triggered: " + message);
    }

    // ====================== UTILITIES ======================

    private void log(String message) {
        String logEntry = "[" + new SimpleDateFormat("HH:mm:ss").format(new Date()) + "] " + message;
        System.out.println(logEntry);
        systemLogs.add(logEntry);
    }

    public void viewNotifications() {
        System.out.println("=== Notifications ===");
        for (String n : notifications) {
            System.out.println(n);
        }
    }

    public void viewReports() {
        System.out.println("=== Reports ===");
        for (String r : reports) {
            System.out.println(r);
        }
    }

    public void simulateHeavyWorkload() {
        log("Starting heavy workload simulation...");
        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(200);
                processPayment("user" + i, random.nextInt(50));
                monitorSystemHealth();
            } catch (Exception e) {
                log("Workload error: " + e.getMessage());
            }
        }
        log("Workload simulation completed.");
    }

    // ====================== MAIN METHOD ======================

    public static void main(String[] args) {
        MegaSystemManager manager = new MegaSystemManager();
        manager.registerUser("alice", "pass123");
        manager.registerUser("bob", "secure!");
        manager.login("alice", "pass123");
        manager.addFunds("alice", 300);
        manager.processPayment("alice", 150);
        manager.generateAnalyticsReport();
        manager.generateFinancialReport();
        manager.enableMaintenanceMode(true);
        manager.monitorSystemHealth();
        manager.enableMaintenanceMode(false);
        manager.exportReports();
        manager.viewReports();
        manager.viewNotifications();
        manager.saveData();
        manager.saveLogsToFile();
        manager.simulateHeavyWorkload();
    }
}

