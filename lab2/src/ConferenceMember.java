import java.util.List;

public class ConferenceMember {
    private int ordinalNumber;
    private List<String> possessedAttributes;
    private List<String> wantedAttributes;

    public ConferenceMember(int ordinalNumber, List<String> possessedAttributes, List<String> wantedAttributes){
        this.ordinalNumber = ordinalNumber;
        this.possessedAttributes = possessedAttributes;
        this.wantedAttributes = wantedAttributes;
    }

    public int getOrdinalNumber(){
        return ordinalNumber;
    }
    public List<String> getPossessedAttributes() {
        return possessedAttributes;
    }

    public List<String> getWantedAttributes() {
        return wantedAttributes;
    }
}
