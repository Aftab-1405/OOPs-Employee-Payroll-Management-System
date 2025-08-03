package org.example;

/**
 * Abstract base class representing an Employee in the payroll system.
 * This class demonstrates the Template Method design pattern by defining
 * a common structure for all employees while allowing subclasses to
 * implement specific salary calculation logic.
 *
 * @author Aftab Nadaf
 * @version 1.0
 * @since 2025
 */
abstract class Employee {

    /** The name of the employee */
    private String empName;

    /** Unique identifier for the employee */
    private int empId;

    /**
     * Constructor to initialize common employee properties.
     *
     * @param empName The name of the employee
     * @param empId   The unique identifier for the employee
     */
    public Employee(String empName, int empId) {
        this.empName = empName;
        this.empId = empId;
    }

    /**
     * Getter method for employee name.
     *
     * @return The name of the employee
     */
    public String getEmpName() {
        return empName;
    }

    /**
     * Getter method for employee ID.
     *
     * @return The unique identifier of the employee
     */
    public int getEmpId() {
        return empId;
    }

    /**
     * Abstract method to calculate salary.
     * This method must be implemented by all concrete subclasses,
     * allowing each employee type to have its own salary calculation logic.
     * This demonstrates the Template Method design pattern.
     *
     * @return The calculated salary for the employee
     */
    public abstract double calculateSalary();

    /**
     * Returns a string representation of the employee.
     * This method provides a formatted display of employee information
     * including the calculated salary from the concrete implementation.
     *
     * @return A formatted string containing employee details
     */
    @Override
    public String toString() {
        return String.format("Employee { Name: %-15s | ID: %-8d | Salary: $%,.2f }",
                this.empName, this.empId, this.calculateSalary());
    }
}
