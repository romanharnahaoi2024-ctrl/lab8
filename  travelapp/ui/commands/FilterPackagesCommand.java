package travelapp.ui.commands;

public class FilterPackagesCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Ви обрали: Пошук/Фільтрація путівок (функція ще не реалізована)");
    }

    @Override
    public String getName() {
        return "Пошук/Фільтрація";
    }
}
