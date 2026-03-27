package application.presentation;

import application.communication.DecisionsController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DecisionsController.createTableInDatabase();

        boolean to_continue = true;
        int answer;
        Scanner scanner = new Scanner(System.in);

        while (to_continue) {

            System.out.println();
            System.out.println("Naciśnij 0 aby zakończyć program.");
            System.out.println("Naciśnij 1 aby dodać decyzję.");
            System.out.println("Naciśnij 2 aby wyświelić decyzje.");
            System.out.println("Naciśnij 3 aby wyszukać decyzje.");
            System.out.println("Naciśnij 4 aby usunąć bazę danych.");
            System.out.println();

            answer = scanner.nextInt();
            scanner.nextLine();

            switch (answer) {
                case 0:
                    to_continue = false;

                    System.out.println();
                    System.out.println("Zakończono działanie programu.");
                    System.out.println();

                    break;
                case 1:
                    System.out.println();
                    System.out.println("Dodaj decyzję [data (dd:mm:yy), komponent, osoba (imię i nazwisko), " +
                            "waga decyzji (od 1 do 5), opis] -> wszystkie dane należy oddzielić klawiszem TAB");
                    System.out.println();

                    String user_input = scanner.nextLine();
                    try {
                        DecisionsController.addDecision(user_input);
                    } catch (Exception e) {
                        System.out.println("Błąd przy parsowaniu danych");
                    }

                    break;
                case 2:
                    DecisionsController.printDatabase();
                    break;
                case 3:
                    System.out.println();
                    System.out.println("Podaj kategorię według której chcesz wyszukać decyzję: [id][date][component][person][importance] " +
                            "-> wszystkie dane należy oddzielić klawiszem TAB");

                    String category = scanner.nextLine();

                    System.out.println("Podaj element według którego chcesz wyszukać decyzję:");
                    System.out.println();

                    String element = scanner.nextLine();

                    DecisionsController.findDecision(category, element);

                    break;

                case 4:
                    System.out.println();
                    System.out.println("CZY JESTEŚ PEWNY ŻE CHCESZ USUNĄĆ BAZĘ DANYCH? TEJ OPERACJI NIE BĘDZIE" +
                            "MOŻNA COFNĄĆ! [TAK/NIE]");
                    System.out.println();

                    String do_remove = scanner.nextLine();

                    DecisionsController.removeDatabase(do_remove);

                    break;
            }
        }
        scanner.close();
    }
}
