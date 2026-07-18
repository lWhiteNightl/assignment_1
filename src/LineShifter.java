import java.util.ArrayList;
import java.util.List;

public class LineShifter {
    private List<ShiftedLine> shiftedLines;

    public LineShifter() {
        this.shiftedLines = new ArrayList<>();
    }

    public void shiftLineWords(LineStorage aStorage) {
        this.shiftedLines.clear();
        
        for (int i = 0; i < aStorage.getLineCount(); i++) {
            String line = aStorage.getLineText(i);
            

            if (line == null || line.trim().isEmpty()) {
                continue; 
            }

            
            List<String> words = new ArrayList<>();

            String word = "";

            for (int j = 0; j < line.length(); j++) {
                char c = line.charAt(j);

                if (c != ' ') {
                    word += c;
                }
                
                else {
                    if (!word.isEmpty()) {
                        words.add(word);
                        word = "";
                    }
                }
            }

            words.add(word);

            
            for (int shift = 0; shift < words.size(); shift++) {
                String shiftedText = "";

                for (int j = 0; j < words.size(); j++) {
                    int index = (shift + j) % words.size();
                    shiftedText += words.get(index) + " ";
                }

                this.shiftedLines.add(new ShiftedLine(shiftedText.trim(), i + 1));
            }
        }
    }

    public List<ShiftedLine> getShiftedLines() {
        return this.shiftedLines;
    }
}