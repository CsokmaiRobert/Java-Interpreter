package view;

import model.exception.MyException;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TextMenu {
    private final Map<String, Command> commands;

    public TextMenu() {
        commands = new HashMap<>();
    }

    public void addCommand(Command c) {
        commands.put(c.getKey(), c);
    }

    private void printMenu() {
        IO.println("\n===== MENU =====");
        for (Command com : commands.values()) {
            IO.println(com.getKey() + ": " + com.getDescription());
        }
        IO.println("================");
    }

    public void show() throws MyException {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            IO.print("Choose an option: ");
            String key = scanner.nextLine();

            Command com = commands.get(key);
            if (com == null) {
                IO.println("Invalid option! Try again.");
                continue;
            }

            com.execute();
        }
    }
}
