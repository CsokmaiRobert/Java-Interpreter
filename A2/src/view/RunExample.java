package view;

import controller.Controller;
import model.exception.MyException;

public class RunExample extends Command {
    private final Controller ctr;

    public RunExample(String key, String description, Controller ctr) {
        super(key, description);
        this.ctr = ctr;
    }

    public void execute() throws MyException {
        IO.println("Running program...");
        ctr.allStep();
        IO.println("Program finished successfully.");
    }
}
