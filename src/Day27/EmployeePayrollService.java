package Day27;

import java.util.Scanner;

public class EmployeePayrollService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Employee Id:");
        int id = sc.nextInt();

        System.out.println("Enter Employee Name:");
        String name = sc.next();

        System.out.println("Enter Employee Salary:");
        double salary = sc.nextDouble();

        EmployeePayroll emp = new EmployeePayroll(id, name, salary);

        System.out.println("Employee Payroll Details:");
        System.out.println(emp);
    }
}

