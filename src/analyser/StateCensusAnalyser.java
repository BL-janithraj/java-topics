package analyser;

import csvbuilder.CSVStateCensus;
import csvbuilder.CSVStateCode;
import dto.StateCensusDTO;
import dto.StateCodeDTO;
import exception.CensusAnalyserException;

import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;

public class StateCensusAnalyser {

    public int loadIndiaCensusData(String csvFilePath)
            throws CensusAnalyserException {
        if (!csvFilePath.endsWith(".csv")) {
            throw new CensusAnalyserException("Invalid file type",
                    CensusAnalyserException.ExceptionType.INVALID_FILE_TYPE);
        }

        try (FileReader reader = new FileReader(csvFilePath)) {
            Iterator<StateCensusDTO> iterator =
                    CSVStateCensus.loadStateCensus(reader);

            int count = 0;
            while (iterator.hasNext()) {
                iterator.next();
                count++;
            }
            return count;

        } catch (IOException e) {
            throw new CensusAnalyserException("File not found",
                    CensusAnalyserException.ExceptionType.FILE_NOT_FOUND);
        }
    }

    public int loadIndiaStateCodeData(String csvFilePath)
            throws CensusAnalyserException {
        if (!csvFilePath.endsWith(".csv")) {
            throw new CensusAnalyserException("Invalid file type",
                    CensusAnalyserException.ExceptionType.INVALID_FILE_TYPE);
        }

        try (FileReader reader = new FileReader(csvFilePath)) {
            Iterator<StateCodeDTO> iterator =
                    CSVStateCode.loadStateCode(reader);

            int count = 0;
            while (iterator.hasNext()) {
                iterator.next();
                count++;
            }
            return count;

        } catch (IOException e) {
            throw new CensusAnalyserException("File not found",
                    CensusAnalyserException.ExceptionType.FILE_NOT_FOUND);
        }
    }
}
