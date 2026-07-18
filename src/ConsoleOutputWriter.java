import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.regex.Pattern;

public class ConsoleOutputWriter extends OutputWriter {
    public static final String BOLD = "\u001B[1m";
    public static final String RESET = "\u001B[0m";

    @Override
    public void writeKwic(List<ShiftedLine> aSortedLines) {
        System.out.println("Index | Circular Shifted Lines | Original Line Index");

        for (int i = 0; i < aSortedLines.size(); i++) {
            ShiftedLine shiftedLine = aSortedLines.get(i);
            System.out.println((i + 1) + " | " + shiftedLine.getShiftedText() + " | " + shiftedLine.getOriginalIndex());
        }
    }

    @Override
    public void writeSearch(String aKeyword, List<String> aResults) {
        if (aResults.isEmpty()) {
            System.out.println("[" + aKeyword + "] not found.");
        } 
        
        else {
            System.out.println(aResults.size() + " sentence(s) found:");
            
            String regex = "(?i)(?<!\\S)" + Pattern.quote(aKeyword) + "(?!\\S)";
            
            for (String res : aResults) {
                String bolded = res.replaceAll(regex, BOLD + "$0" + RESET);
                
                System.out.println(bolded);
            }
        }
    }

    @Override
    public void writeIndex(Map<String, Set<Integer>> anIndexMap) {
        for (Map.Entry<String, Set<Integer>> entry : anIndexMap.entrySet()) {
            StringJoiner joiner = new StringJoiner(", ");

            for (Integer lineNum : entry.getValue()) {
                joiner.add(lineNum.toString());
            }

            System.out.println(entry.getKey() + ", " + joiner.toString());
        }
    }

    @Override
    public void writeMessage(String aMessage) {
        System.out.println(aMessage);
    }
}