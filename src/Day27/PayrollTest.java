package Day27;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class PayrollTest {

    @Test
    public void givenPayrollFile_WhenRead_ShouldReturnCount() throws Exception {
        int count = ReadPayrollFile.printPayroll();
        assertEquals(1, count);
    }
}

