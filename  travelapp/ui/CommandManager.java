package travelapp.ui;

import travelapp.ui.commands.*;
import java.util.*;

public class CommandManager {
    private final Map<Integer, Command> commands = new LinkedHashMap<>();

    public CommandManager() {
        // Реєструємо команди
        commands.put(1, new ListPackagesCommand());
        commands.put(2, new FilterPackagesCommand());
        commands.put(3, new BookPackageCommand());
        commands.put(4, new HelpCommand());
        commands.put(5, new ExitCommand());
    }

    public void showMenu() {
        System.out.println("\n=== МЕНЮ ТУРИСТИЧНОГО АГЕНТСТВА ===");
        for (Map.Entry<Integer, Command> entry : commands.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue().getName());
        }
        System.out.print("Оберіть пункт меню: ");
    }

    public void executeCommand(int choice) {
        Command command = commands.get(choice);
        if (command != null) {
            command.execute();
        } else {
            System.out.println("Невірний вибір! Спробуйте ще раз.");
        }
    }
}
