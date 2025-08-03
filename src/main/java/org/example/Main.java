package org.example;
/**
 * Main class to demonstrate the Employee Payroll System.
 * This class contains the main method and serves as the entry point
 * for testing the payroll system functionality.
 *
 * The demonstration includes:
 * - Creating different types of employees
 * - Adding employees to the payroll system
 * - Displaying employee information
 * - Removing employees from the system
 */
public class Main {

    /**
     * Main method - Entry point of the application.
     * Demonstrates the usage of the payroll system with different employee types.
     *
     * @param args Command line arguments (not used in this application)
     */
    public static void main(String[] args) {
        // Initialize the payroll system
        PayrollSystem payrollSystem = new PayrollSystem();

        // Create different types of employees to demonstrate polymorphism
        FullTimeEmployee fullTimeEmployee = new FullTimeEmployee("Aftab Pathan", 13301, 15300.00);
        PartTimeEmployee partTimeEmployee = new PartTimeEmployee("Pavani Mallala", 13302, 25.50, 35);

        // Display application header
        printHeader("EMPLOYEE PAYROLL MANAGEMENT SYSTEM");

        // Add employees to the system
        printSectionHeader("Adding Employees to Payroll System");
        payrollSystem.addEmployee(fullTimeEmployee);
        payrollSystem.addEmployee(partTimeEmployee);

        // Display all employees
        printSectionHeader("Employee Directory");
        payrollSystem.displayEmployees();

        // Demonstrate employee removal
        printSectionHeader("Removing Employee from System");
        payrollSystem.removeEmployee(13302);

        // Display updated employee list
        printSectionHeader("Updated Employee Directory");
        payrollSystem.displayEmployees();

        // Display application footer
        printFooter();
    }

    /**
     * Utility method to print a formatted application header.
     *
     * @param title The title to be displayed in the header
     */
    private static void printHeader(String title) {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("  " + title);
        System.out.println("═".repeat(80));
    }

    /**
     * Utility method to print a formatted section header.
     *
     * @param sectionName The name of the section
     */
    private static void printSectionHeader(String sectionName) {
        System.out.println("\n" + "─".repeat(60));
        System.out.println("🔹 " + sectionName);
        System.out.println("─".repeat(60));
    }

    /**
     * Utility method to print application footer.
     */
    private static void printFooter() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("  Application execution completed successfully!");
        System.out.println("═".repeat(80));
    }
}