package FileHandlingPrograms;

import java.io.*;

public class TextProgram {
    public static void main(String[] args)  {
        try {
            //  normal file writer.....

     //       FileWriter fileWriter = new FileWriter("demo1.txt", true);
//            fileWriter.write(" man");
//            fileWriter.close();
//            System.out.println("Succesfully created the file");

            //using buffer writer........
//            BufferedWriter bw = new BufferedWriter(fileWriter);
//            bw.write("....................");
//            bw.newLine();
//            bw.newLine();
//            bw.write("hi happy morning to all");
//            System.out.println("Succesfully write the fileName");
            // nrml  file reader...........
            FileReader fr = new FileReader("demo1.txt");
//            int d = fr.read();

//            System.out.print((char) d);
//           d =  fr.read();
//            System.out.print((char) d);
//            d =  fr.read();
//            System.out.print((char) d);
//            d =  fr.read();
//            System.out.print((char) d);
//            d =  fr.read();
//            System.out.print((char) d);
//            d =  fr.read();
//            System.out.print(d);

            // short method....
//            while(d != -1) {
//                System.out.print((char) d);
//                d= fr.read();
//            }

            // by using the buffer Reader
            BufferedReader br = new BufferedReader(fr);
            String  str = br.readLine();
//            System.out.println(str);
//            str = br.readLine();
//            System.out.println(str);
//            str = br.readLine();
//            System.out.println(str);
//            str = br.readLine();
//            System.out.println(str);
            while(str != null) {
                System.out.println(str);
                str = br.readLine();
            }

        } catch (Exception e) {
            System.out.println("Something went wrong");
        }

    }
}
