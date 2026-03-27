import java.util.List;

public class Matches {
    private int member;
    private List<Integer> matchingMembers;
    public Matches(int member, List<Integer> matchingMembers){
        this.member = member;
        this.matchingMembers = matchingMembers;
    }

    public int getMember() {
        return member;
    }

    public List<Integer> getMatchingMembers() {
        return matchingMembers;
    }
}
