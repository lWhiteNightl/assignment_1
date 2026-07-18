import java.util.Scanner;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Correct usage: java -cp out Main <filepath>");
            return;
        }
        OutputWriter writer = new ConsoleOutputWriter();
        String filePath = args[0];
        LineStorage storage = new LineStorage();
        LineShifter shifter = new LineShifter();
        KeywordIndex index = new KeywordIndex();
        Sorter sorter = new AlphabeticalSorter();
        InputReader reader = new TxtInputReader();
        
        reader.readLines(filePath, storage);


        shifter.shiftLineWords(storage);
        index.buildIndex(storage);

        processCommands(storage, shifter, index, sorter, writer);
    }

    private static void processCommands(LineStorage aStorage, LineShifter aShifter, KeywordIndex anIndex, Sorter aSorter, OutputWriter aWriter) {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("Enter a command: kwic, search <keyword>, index, quit");

        while (isRunning && scanner.hasNextLine()) {
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }
            
            String[] tokens = input.split("\\s+", 2);
            String command = tokens[0].toLowerCase();

            switch (command) {
                case "kwic":
                    List<ShiftedLine> lines = aShifter.getShiftedLines();
                    aSorter.sortLines(lines); 
                    aWriter.writeKwic(lines);
                    break;
                    
                case "search":
                    if (tokens.length > 1) {
                        String keyword = tokens[1];
                        List<String> results = anIndex.searchKeyword(keyword, aStorage);
                        aWriter.writeSearch(keyword, results);
                    } else {
                        aWriter.writeMessage("Please provide a keyword to search.");
                    }
                    break;
                    
                case "index":
                    Map<String, Set<Integer>> map = anIndex.getMapIndex();
                    aWriter.writeIndex(map);
                    break;
                    
                case "quit":
                    isRunning = false;
                    aWriter.writeMessage("Exiting Program......");
                    break;
                    
                default:
                    aWriter.writeMessage("Please use the command listed.");
            }
        }
        scanner.close();
    }
}