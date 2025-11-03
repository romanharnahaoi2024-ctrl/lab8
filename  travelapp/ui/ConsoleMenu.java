package travelapp.ui;

import java.util.Scanner;

public class ConsoleMenu {
    private final CommandManager manager = new CommandManager();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            manager.showMenu();
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введіть число!");
                continue;
            }
            manager.executeCommand(choice);
        }
    }
}
