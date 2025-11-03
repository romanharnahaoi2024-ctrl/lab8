package travelapp.ui.commands;

public class BookPackageCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Ви обрали: Забронювати путівку (функція ще не реалізована)");
    }

    @Override
    public String getName() {
        return "Забронювати путівку";
    }
}
