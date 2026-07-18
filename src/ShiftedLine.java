public class ShiftedLine{
    private String shiftedText;
    private int originalIndex;

    public ShiftedLine(String aShiftedText, int anOriginalIndex) {
        this.shiftedText = aShiftedText;
        this.originalIndex = anOriginalIndex;
    }

    public String getShiftedText() {
        return this.shiftedText;
    }

    public int getOriginalIndex() {
        return this.originalIndex;
    }

}