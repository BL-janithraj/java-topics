package Day27;

import java.io.File;

public class FileOperations {

    public static void main(String[] args) throws Exception {

        File file = new File("employee.txt");

        // Check File Exists
        System.out.println("File Exists: " + file.exists());

        // Create Empty File
        file.createNewFile();
        System.out.println("File Created");

        // Delete File
        file.delete();
        System.out.println("File Deleted");

        // Create Directory
        File dir = new File("PayrollDir");
        dir.mkdir();

        // List Files & Directories
        File current = new File(".");
        for (File f : current.listFiles()) {
            System.out.println(f.getName());
        }
    }
}

