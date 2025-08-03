package org.example;

import java.util.ArrayList;

/**
 * PayrollSystem class manages a collection of employees.
 * This class demonstrates composition (has-a relationship with Employee objects)
 * and provides CRUD operations for employee management.
 *
 * Design Pattern: This class acts as a simple repository/manager pattern
 * for handling employee data operations.
 */
public class PayrollSystem {

    /** List to store all employees in the payroll system */
    private ArrayList<Employee> employeeList = new ArrayList<>();

    /**
     * Adds an employee to the payroll system.
     *
     * @param employee The employee object to be added to the system
     */
    public void addEmployee(Employee employee) {
        employeeList.add(employee);
        System.out.println("✓ Employee added successfully: " + employee.getEmpName());
    }

    /**
     * Removes an employee from the payroll system based on employee ID.
     * Uses Java 8 Stream API with lambda expression for efficient removal.
     *
     * @param id The unique identifier of the employee to be removed
     */
    public void removeEmployee(int id) {
        // Using removeIf with lambda expression for efficient removal
        boolean removed = employeeList.removeIf(employee -> employee.getEmpId() == id);

        if (removed) {
            System.out.println("✓ Employee with ID " + id + " has been removed successfully.");
        } else {
            System.out.println("✗ No employee found with ID: " + id);
        }
    }

    /**
     * Displays all employees currently in the payroll system.
     * Provides a formatted output with numbering for better readability.
     * If no employees exist, displays an appropriate message.
     */
    public void displayEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees found in the system.");
            return;
        }

        System.out.println("\n📋 Current Employees in Payroll System:");
        System.out.println("=" .repeat(80));

        // Enhanced loop with counter for professional numbering
        int employeeNumber = 1;
        for (Employee emp : employeeList) {
            System.out.printf("%2d. %s%n", employeeNumber++, emp);
        }

        System.out.println("=" .repeat(80));
        System.out.println("Total Employees: " + employeeList.size());
    }

    /**
     * Gets the total number of employees in the system.
     *
     * @return The count of employees currently in the payroll system
     */
    public int getTotalEmployees() {
        return employeeList.size();
    }
}