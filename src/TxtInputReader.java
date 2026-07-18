import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TxtInputReader extends InputReader {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";

    @Override
    public void readLines(String aFilePath, LineStorage aStorage) {
        try {
            File file = new File(aFilePath);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                //System.out.println(line);
                aStorage.addLineText(line);
            }
            scanner.close();
        } 
        catch (FileNotFoundException e) {
            System.out.println(RED + "Error: Cannot find file " + RESET);
            return;
        }
    }
}