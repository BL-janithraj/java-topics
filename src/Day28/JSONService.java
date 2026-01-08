package Day28;

import com.google.gson.Gson;
import java.io.FileWriter;
import java.util.List;

public class JSONService {

    public static void writeJSON(String fileName, List<ContactPerson> persons)
            throws Exception {
        Gson gson = new Gson();
        FileWriter writer = new FileWriter(fileName);
        gson.toJson(persons, writer);
        writer.close();
    }
}

