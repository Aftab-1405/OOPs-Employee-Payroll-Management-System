package org.example;

/**
 * Concrete implementation of Employee for full-time employees.
 * Full-time employees have a fixed monthly salary regardless of hours worked.
 * This class demonstrates inheritance and method overriding.
 */
public class FullTimeEmployee extends Employee {

    /** Monthly salary for the full-time employee */
    private double monthlySalary;

    /**
     * Constructor for FullTimeEmployee.
     *
     * @param empName       The name of the employee
     * @param empId         The unique identifier for the employee
     * @param monthlySalary The fixed monthly salary
     */
    public FullTimeEmployee(String empName, int empId, double monthlySalary) {
        super(empName, empId); // Call to parent constructor
        this.monthlySalary = monthlySalary;
    }

    /**
     * Calculates salary for full-time employees.
     * For full-time employees, the salary is simply the monthly salary.
     *
     * @return The monthly salary of the full-time employee
     */
    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}
