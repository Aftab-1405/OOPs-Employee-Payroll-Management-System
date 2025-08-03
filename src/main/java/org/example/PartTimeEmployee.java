package org.example;

/**
 * Concrete implementation of Employee for part-time employees.
 * Part-time employees are paid based on hours worked and hourly rate.
 * This class demonstrates polymorphism through method overriding.
 */
public class PartTimeEmployee extends Employee {

    /** Number of hours worked by the part-time employee */
    private int hoursWorked;

    /** Hourly rate for the part-time employee */
    private double hourlyRate;

    /**
     * Constructor for PartTimeEmployee.
     *
     * @param empName     The name of the employee
     * @param empId       The unique identifier for the employee
     * @param hourlyRate  The rate paid per hour
     * @param hoursWorked The number of hours worked
     */
    public PartTimeEmployee(String empName, int empId, double hourlyRate, int hoursWorked) {
        super(empName, empId); // Call to parent constructor
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    /**
     * Calculates salary for part-time employees.
     * Salary is calculated as: hourly rate × hours worked
     *
     * @return The calculated salary based on hours worked and hourly rate
     */
    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}
