import java.util.Scanner;

public class Menu {
    public static void showMainMenu(Scanner sc, User user) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Asosiy menyu ===");
            System.out.println("1. Asosiy");
            System.out.println("2. Bo'limlar");
            System.out.println("3. Barcha kitoblar");
            System.out.println("4. Sotib olish");
            System.out.println("0. Chiqish");
            System.out.print("Tanlang: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    showAsosiy();
                    break;
                case "2":
                    showBolimlar();
                    break;
                case "3":
                    Book.showAllBooks();
                    break;
                case "4":
                    Book.buyBook(sc, user);
                    break;
                case "0":
                    System.out.println("Dastur tugatildi.");
                    running = false;
                    break;
                default:
                    System.out.println("Noto‘g‘ri tanlov! Qayta urinib ko‘ring.");
            }
        }
    }

    private static void showAsosiy() {
        System.out.println("\n📘 Bu Falaq Nashrning konsol dasturi!");
        System.out.println("Bu yerda siz turli foydali kitoblarni topasiz.");
    }

    private static void showBolimlar() {
        System.out.println("\n📚 Bo‘limlar:");
        System.out.println("1. Bestseller");
        System.out.println("2. Yangi qo'shilgan");
        System.out.println("3. Boshqa kitoblar");
        System.out.println("4. Siz uchun maxsus");
    }
}