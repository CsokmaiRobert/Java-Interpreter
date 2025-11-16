package view;

import model.exception.MyException;

public abstract class Command {
    private final String key;
    private final String description;

    public Command(String key, String description) {
        this.key = key;
        this.description = description;
    }

    public abstract void execute() throws MyException;

    public String getKey() {
        return key;
    }

    public String getDescription() {
        return description;
    }
}
