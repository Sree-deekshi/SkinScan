
import java.util.ArrayList;
import java.util.Scanner;

class User {
    String name;
    String username;
    String password;

    User(String name, String username, String password) {
        this.name = name;
        this.username = username;
        this.password = password;
    }
}

public class SkinScanAuth {

    static ArrayList<User> users = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== Welcome to SkinScan =====");
            System.out.println("1. Register");
            System.out.println("2. Login");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    register();
                    break;

                case 2:
                    login();
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    static void register() {

        System.out.println("\n===== User Registration =====");

        System.out.print("Enter your name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

        if (name.isEmpty() || username.isEmpty()) {
            System.out.println("Name and username cannot be empty.");
            return;
        }

        for (User user : users) {
            if (user.username.equalsIgnoreCase(username)) {
                System.out.println("Username already exists!");
                return;
            }
        }

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (password.isEmpty()) {
            System.out.println("Password cannot be empty.");
            return;
        }

        users.add(new User(name, username, password));

        System.out.println("Registration successful!");
    }
    static void login() {

        System.out.println("\n===== User Login =====");

        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        for (User user : users) {

            if (user.username.equalsIgnoreCase(username)
                    && user.password.equals(password)) {

                System.out.println("\nLogin successful!");
                System.out.println("Welcome, " + user.name + "!");

                userMenu(user);
                return;
            }
        }

        System.out.println("Invalid username or password!");
    }
    static void userMenu(User user) {

        while (true) {

            System.out.println("\n===== SkinScan User Menu =====");
            System.out.println("1. Logout");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.println("Logged out successfully!");
                return;
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
