import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class OutputWriter {
    public abstract void writeKwic(List<ShiftedLine> aSortedLines);
    public abstract void writeSearch(String aKeyword, List<String> aResults);
    public abstract void writeIndex(Map<String, Set<Integer>> anIndexMap);
    public abstract void writeMessage(String aMessage);
}