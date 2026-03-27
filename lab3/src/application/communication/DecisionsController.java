package application.communication;

import application.logic.Decision;
import application.logic.database.Database;
import application.logic.parser.ParserAddingDecision;
import application.logic.parser.ParserFindingDecision;

import java.util.Objects;

public class DecisionsController {
    public static void createTableInDatabase(){
        Database.createTable();
    }

    public static void addDecision(String user_input) throws Exception{
        ParserAddingDecision parse = new ParserAddingDecision();
        Decision decision = parse.ParserAddingDecision(user_input);

        if (decision != null) {
            Database.insertDecision(decision);
        } else {
            System.out.println("Nie udało się dodać decyzji z powodu błędnego formatu danych.");
        }
    }

    public static void printDatabase(){
        Database.printDatabase();
    }

    public static void findDecision(String category, String element){
        ParserFindingDecision parse2 = new ParserFindingDecision();
        Database.searchForInDatabase(category, parse2.ParserFindingDecision(category,element));
    }

    public static void removeDatabase(String answer2){
        if(Objects.equals(answer2, "TAK") || Objects.equals(answer2, "tak"))
            Database.removeDatabase("decisions.db");

        else if (Objects.equals(answer2, "NIE") || Objects.equals(answer2, "nie"))
            System.out.println("Baza danych nie zostanie usunięta.");

        else
            System.out.println("Nieprawidłowa odpowiedź. Spróbuj jeszcze raz.");

    }

}
