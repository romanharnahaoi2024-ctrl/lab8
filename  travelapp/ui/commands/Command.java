package travelapp.ui.commands;

// Базовий інтерфейс для всіх команд
public interface Command {
    void execute();
    String getName(); // для виведення назви команди у меню
}
