package csvbuilder;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import dto.StateCodeDTO;
import exception.CensusAnalyserException;

import java.io.Reader;
import java.util.Iterator;

public class CSVStateCode {

    public static Iterator<StateCodeDTO> loadStateCode(Reader reader)
            throws CensusAnalyserException {
        try {
            CsvToBean<StateCodeDTO> csvToBean = new CsvToBeanBuilder<StateCodeDTO>(reader)
                    .withType(StateCodeDTO.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build();
            return csvToBean.iterator();
        } catch (IllegalStateException e) {
            throw new CensusAnalyserException("Invalid CSV format",
                    CensusAnalyserException.ExceptionType.INVALID_HEADER);
        }
    }
}
