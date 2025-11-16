package view;

public class ExitCommand extends Command {
    public ExitCommand(String key, String description) {
        super(key, description);
    }

    public void execute() {
        IO.println("Exiting interpreter...");
        System.exit(0);
    }
}
