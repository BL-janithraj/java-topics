package Day27;

import java.io.BufferedReader;
import java.io.FileReader;

public class ReadPayrollFile {

    public static int printPayroll() throws Exception {

        BufferedReader br = new BufferedReader(new FileReader("payroll.txt"));
        String line;
        int count = 0;

        while ((line = br.readLine()) != null) {
            System.out.println(line);
            count++;
        }
        br.close();
        return count;
    }

    public static void main(String[] args) throws Exception {
        int entries = printPayroll();
        System.out.println("Total Entries: " + entries);
    }
}

