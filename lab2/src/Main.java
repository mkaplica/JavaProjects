import java.io.FileNotFoundException;
import java.util.*;

public class Main {
    private static final int numberOfConnectedPeople = 5;

    public static void main(String[] args) throws FileNotFoundException {

        if (args.length != 1) {
            System.out.println("Należy użyć: java -jar lab2.jar <ścieżka do pliku danych>");
            return;
        }

        String pathname = args[0];

        ReadFile read = new ReadFile(pathname);
        List <String> data = read.readfile();

        WriteToFile write = new WriteToFile();

        int number_of_members = data.size();

        System.out.println("Wczytane dane:");
        System.out.println("-----------------------------------------------------------------------------------------------");
        List<ConferenceMember> members = getConferenceMembers(number_of_members, data);
        for (ConferenceMember member : members) {
            System.out.println(member.getOrdinalNumber() + "--->" + member.getPossessedAttributes() + " - " + member.getWantedAttributes());
        }
        System.out.println("-----------------------------------------------------------------------------------------------");
        System.out.println();

        if(number_of_members <= numberOfConnectedPeople){
            System.out.println("-----------------------------------------------------------------------------------------------");
            System.out.println("Zbyt mało podanych osób: Nie da się przypisać im " + numberOfConnectedPeople + " innych osób. " +
                    "Przypisane zostanie im: " + (number_of_members-1) + " osób.");
            System.out.println("-----------------------------------------------------------------------------------------------");
        }
        System.out.println();

        System.out.println("-----------------------------------------------------------------------------------------------");
        List<Matches> matched = saveMatchesForMember(members);
        System.out.println("-----------------------------------------------------------------------------------------------");
        System.out.println();

        System.out.println("-----------------------------------------------------------------------------------------------");
        write.writeToFile(matched);
        System.out.println("-----------------------------------------------------------------------------------------------");
    }

    private static List<Matches> saveMatchesForMember(List<ConferenceMember> members) {
        List<Matches> matchedMembers = new ArrayList<>();

        for (ConferenceMember member : members) {
            List<Integer> connectedMembers = new ArrayList<>();
            Map<Integer, Integer> scoreMap = new HashMap<>();

            for (ConferenceMember other : members) {
                if (member.getOrdinalNumber() != other.getOrdinalNumber()) {
                    int score = calculateMatchScore(member, other);
                    if(score == 1)
                        System.out.println("Znalezione dopasowanie dla uczestnika nr: " + member.getOrdinalNumber() + " ---> " + other.getOrdinalNumber());
                    scoreMap.put(other.getOrdinalNumber(), score);
                }
            }

            List<Map.Entry<Integer, Integer>> sortedMatches = scoreMap.entrySet().stream()
                    .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                    .limit(numberOfConnectedPeople)
                    .toList();

            for (Map.Entry<Integer, Integer> entry : sortedMatches) {
                connectedMembers.add(entry.getKey());
            }

            Matches group = new Matches(member.getOrdinalNumber(), connectedMembers);
            matchedMembers.add(group);
        }
        return matchedMembers;
    }

    private static int calculateMatchScore(ConferenceMember member, ConferenceMember other) {
        int score = 0;

        for (String wanted : member.getWantedAttributes()) {
            if (other.getPossessedAttributes().contains(wanted)) {
                score++;
            }
        }
        return score;
    }

    private static List<ConferenceMember> getConferenceMembers(int number_of_members, List<String> data) {
        List<ConferenceMember> members = new ArrayList<>();

        for (int i = 0; i < number_of_members; i++) {
            String[] parse = data.get(i).split("\t");

            List<String> possessedAttributes = Arrays.asList(parse[1].split(","));
            List<String> wantedAttributes = Arrays.asList(parse[2].split(","));

            ConferenceMember member = new ConferenceMember(i + 1, possessedAttributes, wantedAttributes);

            members.add(member);
        }
        return members;
    }
}