package travelapp; // 👈 важливо, щоб збігалося з шляхом у структурі

import travelapp.ui.ConsoleMenu;

public class Application {
    public static void main(String[] args) {
        System.out.println("Ласкаво просимо до програми «Туристичні путівки»!");
        new ConsoleMenu().run(); // Запуск консольного меню
    }
}
