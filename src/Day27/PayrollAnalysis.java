package Day27;
import java.io.BufferedReader;
import java.io.FileReader;

public class PayrollAnalysis {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader("payroll.txt"));
        String line;
        double totalSalary = 0;

        while ((line = br.readLine()) != null) {
            String[] data = line.split(" ");
            totalSalary += Double.parseDouble(data[2]);
        }
        br.close();

        System.out.println("Total Salary: " + totalSalary);
    }
}

