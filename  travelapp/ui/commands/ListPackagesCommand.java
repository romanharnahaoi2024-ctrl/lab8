package travelapp.ui.commands;

public class ListPackagesCommand implements Command {

    @Override
    public void execute() {
        System.out.println("Ви обрали: Переглянути каталог путівок (функція ще не реалізована)");
    }

    @Override
    public String getName() {
        return "Переглянути каталог путівок";
    }
}
