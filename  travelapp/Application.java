import service.PackageService;
import storage.PackageRepository;
import ui.ConsoleMenu;

public class Application {
    public static void main(String[] args) {
        String packagesFile = "data/packages.csv";
        String bookingsFile = "data/bookings.csv";

        PackageRepository repo = new PackageRepository(packagesFile, bookingsFile);
        PackageService service = new PackageService(repo);

        try {
            service.load();
        } catch (Exception e) {
            System.out.println("⚠️ Не вдалося завантажити файли: " + e.getMessage());
        }

        new ConsoleMenu(service).run();

        try {
            service.save();
        } catch (Exception e) {
            System.out.println("⚠️ Помилка збереження: " + e.getMessage());
        }
    }
}