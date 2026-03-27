import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReadFile {
    private final String pathname;
    public ReadFile(String pathname) {
        this.pathname = pathname;
    }
    List<String> readfile() throws FileNotFoundException {
        List<String>data = new ArrayList<>();
        File file = new File(pathname);
        try (Scanner in = new Scanner(file)) {
            if (!in.hasNextLine()) {
                throw new IllegalArgumentException("Plik jest pusty. Dane muszą być podane w formacie: " +
                        "[numer uczestnika]+[tab]+[jego cechy]+[tab]+[poszukiwane cechy]");
            }
            while (in.hasNextLine()) {
                String line = in.nextLine();

                String[] parts = line.split("\t");

                if (parts.length != 3) {
                    throw new IllegalArgumentException("Niepoprawny format danych. Plik powinien zawierać: " +
                            "[numer uczestnika]+[tab]+[posiadane cechy]+[tab]+[poszukiwane cechy]");
                }

                try {
                    Integer.parseInt(parts[0]);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Niepoprawny numer uczestnika: " + parts[0]);
                }

                data.add(line);
            }
        }
        return data;
    }
}
