package travelapp.ui.commands;

public class HelpCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Довідка: тут буде опис команд у фінальній версії.");
    }

    @Override
    public String getName() {
        return "Довідка";
    }
}
