package application.logic;

public class Decision {
    private Date date;
    private String component;
    private Person person;
    private int importance;
    private String description;

    public Decision(Date date, String component, Person person, int importance, String description){
        this.date = date;
        this.component = component;
        this.person = person;
        this.importance = importance;
        this.description = description;
    }

    public Date getDate() {
        return date;
    }

    public String getComponent() {
        return component;
    }

    public Person getPerson() {
        return person;
    }

    public int getImportance() {
        return importance;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "["+date.toString()+" - "+component+" - "+person.toString()+" - "+importance+" - "+description+"]";
    }
}
