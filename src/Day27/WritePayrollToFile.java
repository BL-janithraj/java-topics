package Day27;
import java.io.FileWriter;
import java.io.IOException;

public class WritePayrollToFile {

    public static void writeEmployee(EmployeePayroll emp) throws IOException {

        FileWriter writer = new FileWriter("payroll.txt", true);
        writer.write(emp.toString() + "\n");
        writer.close();
    }

    public static void main(String[] args) throws IOException {
        EmployeePayroll emp = new EmployeePayroll(1, "John", 50000);
        writeEmployee(emp);
    }
}

