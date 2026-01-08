package Day28;

import com.opencsv.CSVWriter;
import java.io.FileWriter;
import java.util.List;

public class CSVService {

    public static void writeCSV(String fileName, List<ContactPerson> persons)
            throws Exception {

        CSVWriter writer = new CSVWriter(new FileWriter(fileName));
        for (ContactPerson p : persons) {
            writer.writeNext(new String[]{
                    p.getFirstName(), p.getCity(), p.getState(), p.getZip()
            });
        }
        writer.close();
    }
}

