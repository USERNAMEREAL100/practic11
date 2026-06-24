import java.util.Comparator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        UserRegistry registry =
                new UserRegistry();

        Scanner sc =
                new Scanner(System.in);

        while (true) {

            System.out.println("\n--- MENU ---");
            System.out.println("1. Register user");
            System.out.println("2. Login user");
            System.out.println("3. Logout user");
            System.out.println("4. Check if user is registered");
            System.out.println("5. Remove user");
            System.out.println("6. Show all users");
            System.out.println("7. Show total users");
            System.out.println("8. Show logged-in users");
            System.out.println("9. Sort users by name");
            System.out.println("0. Exit");

            System.out.print("Choose: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            }
            catch (Exception e) {
                System.out.println("Invalid input");
                continue;
            }

            switch (choice) {

                case 1 -> {
                    System.out.print("Login: ");
                    String login = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    registry.registerUser(
                            login,
                            password);
                }

                case 2 -> {
                    System.out.print("Login: ");
                    String login = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    registry.loginUser(
                            login,
                            password);
                }

                case 3 -> {
                    System.out.print("User ID: ");

                    int id =
                            Integer.parseInt(
                                    sc.nextLine());

                    registry.logoutUser(id);
                }

                case 4 -> {
                    System.out.print("Login: ");

                    String login =
                            sc.nextLine();

                    System.out.println(
                            registry.isUserRegistered(
                                    login));
                }

                case 5 -> {
                    System.out.print("User ID: ");

                    int id =
                            Integer.parseInt(
                                    sc.nextLine());

                    registry.removeUser(id);
                }

                case 6 -> {
                    registry.displayAllUsers();
                }

                case 7 -> {
                    registry.printTotalUsers();
                }

                case 8 -> {

                    System.out.println(
                            "Logged-in users:");

                    for (User user :
                            registry.getFiltered(
                                    User::isLoggedIn)) {

                        System.out.println(
                                user.getIdentifier()
                                        .getName());
                    }
                }

                case 9 -> {

                    System.out.println(
                            "Users sorted by name:");

                    for (User user :
                            registry.getInOrder(
                                    Comparator.comparing(
                                            u -> u.getIdentifier()
                                                    .getName()
                                    ))) {

                        System.out.println(
                                user.getIdentifier()
                                        .getName());
                    }
                }

                case 0 -> {
                    System.out.println(
                            "System shutdown...");
                    return;
                }

                default ->
                        System.out.println(
                                "Invalid option");
            }
        }
    }
}