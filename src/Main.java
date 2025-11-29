import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ismingizni kiriting: ");
        String name = sc.nextLine();

        System.out.print("Telefon raqamingizni kiriting (+998): ");
        String phone = sc.nextLine();

        User user = new User(name, phone);

        System.out.println("\nHush kelibsiz, " + user.getName());

        Menu.showMainMenu(sc, user);

    }
}