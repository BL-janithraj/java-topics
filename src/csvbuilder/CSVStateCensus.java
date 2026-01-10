package csvbuilder;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import dto.StateCensusDTO;
import exception.CensusAnalyserException;

import java.io.Reader;
import java.util.Iterator;

public class CSVStateCensus {

    public static Iterator<StateCensusDTO> loadStateCensus(Reader reader)
            throws CensusAnalyserException {
        try {
            CsvToBean<StateCensusDTO> csvToBean = new CsvToBeanBuilder<StateCensusDTO>(reader)
                    .withType(StateCensusDTO.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build();
            return csvToBean.iterator();
        } catch (IllegalStateException e) {
            throw new CensusAnalyserException("Invalid CSV format",
                    CensusAnalyserException.ExceptionType.INVALID_HEADER);
        }
    }
}
