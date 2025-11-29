import java.util.Scanner;

public class Book {

    private static final String[] titles = {
            "Yig'loqi bolaga 50 chora",
            "Qulog'im senda qizim",
            "Farzand tarbiyasida 700 saboq",
            "Foten",
            "Yosh qizga nasihat"
    };

    private static final int[] prices = {36000, 65000, 45000, 40000, 39000};


    public static void showAllBooks() {
        System.out.println("\n Barcha kitoblar:");
        for (int i = 0; i < titles.length; i++) {
            System.out.println((i + 1) + ". " + titles[i] + " - " + prices[i] + " so'm");
        }
    }

    public static void buyBook(Scanner sc, User user) {
        showAllBooks();
        System.out.print("\nQaysi kitobni olmoqchisiz : ");
        int tanlov = Integer.parseInt(sc.nextLine());

        System.out.print("Nechta dona olasiz: ");
        int soni = Integer.parseInt(sc.nextLine());

        int narx = prices[tanlov - 1];
        int jami = narx * soni;

        System.out.println("\n✅ Buyurtma qabul qilindi!");
        System.out.println("Ism: " + user.getName());
        System.out.println("Telefon: " + user.getPhone());
        System.out.println("Kitob: " + titles[tanlov - 1]);
        System.out.println("Dona: " + soni);
        System.out.println("Jami summa: " + jami + " so'm");
        System.out.println("\nRaxmat! Tez orada siz bilan bog‘lanamiz. 📞");
    }
}