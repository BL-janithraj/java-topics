package Day28;

import java.io.*;
import java.util.List;

public class FileIOService {

    public static void writeToFile(String fileName, List<ContactPerson> persons)
            throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
        for (ContactPerson p : persons) {
            writer.write(p.toString());
            writer.newLine();
        }
        writer.close();
    }

    public static void readFromFile(String fileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();
    }
}

