import analyser.StateCensusAnalyser;
import exception.CensusAnalyserException;
import org.junit.Assert;
import org.junit.Test;

public class StateCensusAnalyserTest {

    private static final String CENSUS_CSV = "./census-data/IndiaStateCensusData.csv";
    private static final String STATE_CODE_CSV = "./census-data/IndiaStateCode.csv";

    // TC 1.1 Happy Case
    @Test
    public void givenCensusCSVFile_ShouldReturnCorrectRecords() throws Exception {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        int count = analyser.loadIndiaCensusData(CENSUS_CSV);
        Assert.assertEquals(29, count);
    }

    // TC 1.2 Incorrect File
    @Test
    public void givenIncorrectFile_ShouldThrowException() {
        try {
            new StateCensusAnalyser().loadIndiaCensusData("./wrong.csv");
        } catch (CensusAnalyserException e) {
            Assert.assertEquals(
                    CensusAnalyserException.ExceptionType.FILE_NOT_FOUND, e.type);
        }
    }

    // TC 1.3 Incorrect Type
    @Test
    public void givenIncorrectType_ShouldThrowException() {
        try {
            new StateCensusAnalyser().loadIndiaCensusData("./data.txt");
        } catch (CensusAnalyserException e) {
            Assert.assertEquals(
                    CensusAnalyserException.ExceptionType.INVALID_FILE_TYPE, e.type);
        }
    }

    // UC 2 Happy Case
    @Test
    public void givenStateCodeCSV_ShouldReturnCorrectRecords() throws Exception {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        int count = analyser.loadIndiaStateCodeData(STATE_CODE_CSV);
        Assert.assertEquals(29, count);
    }
}
