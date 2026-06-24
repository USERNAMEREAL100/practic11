import java.util.*;
import java.util.function.Predicate;

public class UserRegistry {

    private Map<UserIdentifier, User> users = new HashMap<>();
    private int idCounter = 1;

    public void registerUser(String name, String password) {

        for (UserIdentifier identifier : users.keySet()) {
            if (identifier.getName().equals(name)) {
                System.out.println("User already exists: " + name);
                return;
            }
        }

        UserIdentifier key =
                new UserIdentifier(idCounter, name);

        User user = new User(key, password);

        users.put(key, user);

        System.out.println(
                "Registered: " + name +
                " | ID: " + idCounter);

        idCounter++;
    }

    public void loginUser(String name, String password) {

        for (User user : users.values()) {

            if (user.getIdentifier().getName().equals(name)
                    && user.getPassword().equals(password)) {

                user.setLoggedIn(true);

                System.out.println(
                        "Login successful: " + name);

                return;
            }
        }

        System.out.println(
                "Unable to identify or authenticate user");
    }

    public void logoutUser(int id) {

        for (User user : users.values()) {

            if (user.getIdentifier().getId() == id) {

                user.setLoggedIn(false);

                System.out.println("Logout successful");

                return;
            }
        }

        System.out.println("User not found");
    }

    public boolean isUserRegistered(String name) {

        for (UserIdentifier identifier : users.keySet()) {

            if (identifier.getName().equals(name)) {
                return true;
            }
        }

        return false;
    }

    public void removeUser(int id) {

        UserIdentifier keyToRemove = null;

        for (UserIdentifier identifier : users.keySet()) {

            if (identifier.getId() == id) {
                keyToRemove = identifier;
                break;
            }
        }

        if (keyToRemove != null) {

            users.remove(keyToRemove);

            System.out.println("User removed");
        }
        else {
            System.out.println("User not found");
        }
    }

    public LinkedList<User> getUserList() {
        return new LinkedList<>(users.values());
    }

    public LinkedList<User> getInOrder(
            Comparator<User> comparator) {

        LinkedList<User> list =
                new LinkedList<>(users.values());

        list.sort(comparator);

        return list;
    }

    public LinkedList<User> getFiltered(
            Predicate<User> predicate) {

        LinkedList<User> result =
                new LinkedList<>();

        for (User user : users.values()) {

            if (predicate.test(user)) {
                result.add(user);
            }
        }

        return result;
    }

    public void displayAllUsers() {

        for (User user : users.values()) {

            System.out.println(
                    "ID: " +
                    user.getIdentifier().getId() +
                    " | Name: " +
                    user.getIdentifier().getName() +
                    " | LoggedIn: " +
                    user.isLoggedIn()
            );
        }
    }

    public void printTotalUsers() {
        System.out.println(
                "Total users: " + users.size());
    }
}