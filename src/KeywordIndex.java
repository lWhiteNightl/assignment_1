import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.List;
import java.util.ArrayList;

public class KeywordIndex {
    private Map<String, Set<Integer>> mapIndex;

    public KeywordIndex() {
        this.mapIndex = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    }

    public void buildIndex(LineStorage aStorage) {
        this.mapIndex.clear();
        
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
            for (String w : words) {
                if (!w.isEmpty()) {
                    this.mapIndex.putIfAbsent(w, new TreeSet<>());
                    this.mapIndex.get(w).add(i + 1);
                }
            }
        }
    }

    public List<String> searchKeyword(String aKeyword, LineStorage aStorage) {
        List<String> results = new ArrayList<>();
        
        Set<Integer> lineNumbers = this.mapIndex.get(aKeyword);
        
        if (lineNumbers != null) {
            for (int n : lineNumbers) {
                String originalLine = aStorage.getLineText(n - 1);
                
                results.add(n + " " + originalLine);
            }
        }
        return results;
    }

    public Map<String, Set<Integer>> getMapIndex() {
        return this.mapIndex;
    }
}