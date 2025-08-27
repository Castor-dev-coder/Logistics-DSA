package DSA_Logistics;

import java.util.*;

class CircularLinkedList {
    static class Node {
        String order;
        Node next, prev;

        Node(String order) {
            this.order = order;
            this.next = this.prev = null;
        }
    }

    private Node head = null;

    void addOrder(String order) {
        Node newNode = new Node(order);
        if (head == null) {
            head = newNode;
            head.next = head.prev = head;
        } else {
            Node tail = head.prev;
            tail.next = newNode;
            newNode.prev = tail;
            newNode.next = head;
            head.prev = newNode;
        }
    }

    void displayOrders() {
        if (head == null) {
            System.out.println("No orders yet.");
            return;
        }
        Node temp = head;
        do {
            System.out.println("- " + temp.order);
            temp = temp.next;
        } while (temp != head);
    }
}

public class Logistics {
    static Scanner sc = new Scanner(System.in);
    static CircularLinkedList orders = new CircularLinkedList();
    static Map<String, String> accounts = new HashMap<>();


    static boolean validateUsername(String username) {
        return username.matches("[a-zA-Z]{1,10}");
    }

    static boolean validatePassword(String password) {
        return password.length() <= 15;
    }

    static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void userMenu(String username) {
        String[] phones = {
                "Samsung Galaxy S24", "iPhone 15 Pro", "Oppo Reno 10",
                "Xiaomi Redmi Note 13", "Vivo V30 Pro", "Google Pixel 8"
        };

        while (true) {
            clearScreen();
            System.out.println("===== User Menu (" + username + ") =====");
            System.out.println("Available Phones:");
            for (int i = 0; i < phones.length; i++) {
                System.out.println((i + 1) + ". " + phones[i]);
            }
            System.out.println("7. View Orders");
            System.out.println("8. Logout");
            System.out.print("Choose option: ");

            String choice = sc.nextLine();
            if (!choice.matches("[1-8]")) {
                System.out.println("Invalid input. Try again.");
                sc.nextLine();
                continue;
            }

            int opt = Integer.parseInt(choice);
            if (opt >= 1 && opt <= phones.length) {
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();
                sc.nextLine();
                orders.addOrder(phones[opt - 1] + " x" + qty);
                System.out.println("Order added!");
            } else if (opt == 7) {
                orders.displayOrders();
            } else if (opt == 8) {
                break;
            }
            System.out.println("Press Enter to continue...");
            sc.nextLine();
        }
    }

    static void adminMenu() {
        while (true) {
            clearScreen();
            System.out.println("===== Admin Menu =====");
            System.out.println("1. View Orders");
            System.out.println("2. Approve All Orders");
            System.out.println("3. Deny All Orders");
            System.out.println("4. Logout");
            System.out.print("Choose option: ");

            String choice = sc.nextLine();
            if (!choice.matches("[1-4]")) {
                System.out.println("Invalid input. Try again.");
                sc.nextLine();
                continue;
            }

            int opt = Integer.parseInt(choice);
            switch (opt) {
                case 1 -> orders.displayOrders();
                case 2 -> System.out.println("All orders approved!");
                case 3 -> System.out.println("All orders denied!");
                case 4 -> { return; }
            }
            System.out.println("Press Enter to continue...");
            sc.nextLine();
        }
    }

    public static void main(String[] args) {
        while (true) {
            clearScreen();
            System.out.println("===== Main Menu =====");
            System.out.println("1. Register User");
            System.out.println("2. User Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            String choice = sc.nextLine();
            if (!choice.matches("[1-4]")) {
                System.out.println("Invalid input. Try again.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case "1" -> {
                    System.out.print("Enter username (letters only, max 10 chars): ");
                    String user = sc.nextLine();
                    if (!validateUsername(user)) {
                        System.out.println("Invalid username! Must be 1–10 letters only.");
                        break;
                    }
                    if (accounts.containsKey(user)) {
                        System.out.println("This username is already registered!");
                        break;
                    }
                    System.out.print("Enter password (up to 15 chars, can include symbols): ");
                    String pass = sc.nextLine();
                    if (!validatePassword(pass)) {
                        System.out.println("Invalid password! Max 15 characters.");
                        break;
                    }
                    accounts.put(user, pass);
                    System.out.println("User registered successfully!");
                }

                case "2" -> {
                    System.out.print("Enter username: ");
                    String userLogin = sc.nextLine();
                    System.out.print("Enter password: ");
                    String passLogin = sc.nextLine();

                    if (accounts.containsKey(userLogin) && accounts.get(userLogin).equals(passLogin)) {
                        userMenu(userLogin);
                    } else {
                        System.out.println("Invalid login! Please register first.");
                        sc.nextLine();
                    }
                }

                case "3" -> {
                    System.out.print("Enter admin username: ");
                    String adminUser = sc.nextLine();
                    System.out.print("Enter admin password: ");
                    String adminPass = sc.nextLine();
                    if (adminUser.equals("admin") && adminPass.equals("admin")) {
                        adminMenu();
                    } else {
                        System.out.println("Invalid admin credentials!");
                        sc.nextLine();
                    }
                }

                case "4" -> {
                    System.out.println("Exiting system...");
                    return;
                }
            }
        }
    }
}
