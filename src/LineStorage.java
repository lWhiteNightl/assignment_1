import java.util.ArrayList;
import java.util.List;

public class LineStorage {
    private List<String> lines;

    public LineStorage() {
        this.lines = new ArrayList<>();
    }

    public String getLineText(int aLineIndex) {
        return this.lines.get(aLineIndex);
    }

    public void addLineText(String aText) {
        this.lines.add(aText);
    }

    public int getLineCount() {
        return this.lines.size();
    }
}
