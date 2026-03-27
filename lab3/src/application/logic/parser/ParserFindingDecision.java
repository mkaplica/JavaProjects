package application.logic.parser;

import application.logic.Date;
import application.logic.Person;

import java.util.Objects;

public class ParserFindingDecision {
    public String ParserFindingDecision(String category, String element){
        try {
            if (Objects.equals(category, "date")) {
                String[] parse = element.split("\t");

                int day = Integer.parseInt(parse[0]);
                int month = Integer.parseInt(parse[1]);
                int year = Integer.parseInt(parse[2]);

                try {
                    Date date = new Date(day, month, year);
                    return date.toString();
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                return null;

            } else if (Objects.equals(category, "person")) {
                String[] parse = element.split("\t");

                String name = parse[0];
                String surname = parse[1];

                Person person = new Person(name, surname);
                return person.toString();
            } else
                return element;
        }catch (Exception e) {
            System.out.println("Błędny format podanych danych.");
        }
        return null;
    }
}
