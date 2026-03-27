package application.logic.parser;

import application.logic.Date;
import application.logic.Decision;
import application.logic.Person;

public class ParserAddingDecision {
    public Decision ParserAddingDecision(String user_input) throws Exception{
        String[] parse = user_input.split("\t");

        int day = Integer.parseInt(parse[0]);
        int month = Integer.parseInt(parse[1]);
        int year = Integer.parseInt(parse[2]);
        String component = parse[3];
        String name = parse[4];
        String surname = parse[5];
        int importance = Integer.parseInt(parse[6]);
        String description = parse[7];
        if (importance > 5 || importance < 1)
            throw new IllegalArgumentException("Nieprawidłowa waga decyzji");

        Date date = new Date(day, month, year);
        Person person = new Person(name, surname);
        return new Decision(date, component, person, importance, description);
    }
}
