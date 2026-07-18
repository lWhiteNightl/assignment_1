import java.util.List;

public class AlphabeticalSorter extends Sorter {
    
    @Override
    public void sortLines(List<ShiftedLine> aList) {
        
        for (int i = 0; i < aList.size() - 1; i++) {

            for (int j = 0; j < aList.size() - i - 1; j++) {
                ShiftedLine currentLine = aList.get(j);
                ShiftedLine nextLine = aList.get(j + 1);

                if (currentLine.getShiftedText().compareToIgnoreCase(nextLine.getShiftedText()) > 0) {
                    aList.set(j, nextLine);
                    aList.set(j + 1, currentLine);
                }
            }
        }
    }
}