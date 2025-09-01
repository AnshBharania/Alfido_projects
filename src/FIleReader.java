import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FIleReader {
    public static void main(String[] args) {
        File file = new File("Alfido.txt");
        try {
            file.createNewFile();
        } catch (IOException e) {
            System.out.println("unable to create this file");
            throw new RuntimeException(e);
        }

        try {
            FileWriter fileWriter = new FileWriter("Alfido.txt");
            fileWriter.write("My name is Ansh Bharania");
            fileWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

      file = new File("Alfido.txt");
        try {
            Scanner sc  = new Scanner(file);
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
