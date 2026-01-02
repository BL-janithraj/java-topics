package FileHandlingPrograms;

import java.io.File;

public class FileProgram {
    public static void main(String[] args) {
        try {
            File f = new File("sample.txt");
            if(f.createNewFile()) {
  System.out.println("Succesfully create a file");
            }
        } catch (Exception e) {
            System.out.println("something went wrong");
        }

    }
}
