import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.List;

public class WriteToFile{
    public void writeToFile(List<Matches> matches) throws FileNotFoundException {
        PrintWriter save = new PrintWriter("wyniki.txt");
        for(Matches match: matches)
            save.println("Dopasowania dla osoby nr: " + match.getMember() + "--->" + match.getMatchingMembers());
        save.close();
        System.out.println("Wyniki zapisano do pliku [wyniki.txt]");
    }
}
