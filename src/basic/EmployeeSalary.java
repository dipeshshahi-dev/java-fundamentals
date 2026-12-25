package variables_dataTypes;

public class EmployeeSalary {
    public static void main (String[] args) {

        String employeeName = "Dipesh Shahi";
        int employeeId = 1005;
        String jobTitle = "Cashier";
        int age = 21;
        int hoursWorked = 18;
        double hourlyRate = 12.75d;
        double weeklySalary = 229.50d;
        char performanceRating = 'A';
        boolean isPartTimeEmployee = true;

        System.out.println("===== EMPLOYEE INFORMATION =====");
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Age: " + age);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: £" + hourlyRate);
        System.out.println("Weekly Salary: £" + weeklySalary);
        System.out.println("Performance Rating: " + performanceRating);
        System.out.println("Part-Time Employee: " + isPartTimeEmployee);

        //widening casting
        double newHoursWorked = hoursWorked;
        long newEmployeeId = employeeId;

        //narrow casting
        int newHourlyRate = (int) hourlyRate;
        int newWeeklySalary = (int) weeklySalary;

        //displaying type casting results
        System.out.println("===== TYPE CASTING RESULTS =====");
        System.out.println("Hours Worked (double): " + newHoursWorked);
        System.out.println("Hourly Rate (int): £" + newHourlyRate);
        System.out.println("Weekly Salary (int): £" + newWeeklySalary);
        System.out.println("Employee ID (long): " + newEmployeeId);
    }
}
