package controller;

import model.User;
import service.MailService;
import view.MailView;

import java.util.Scanner;

public class MailController {
    private MailService service = new MailService();
    private MailView view = new MailView();
    private Scanner sc = new Scanner(System.in);

    public void start() {
        while (true) {
            view.showWelcomeMenu();
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> signUp();
                case 2 -> signIn();
                case 3 -> { return; } // Exit
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void signUp() {
        System.out.print("Enter Mail ID: ");
        String mailId = sc.nextLine();
        System.out.print("Enter Password: ");
        String pwd = sc.nextLine();

        if (service.signUp(mailId, pwd)) {
            System.out.println("Sign-up successful!");
        } else {
            System.out.println("Sign-up failed. Try again!");
        }
    }

    private void signIn() {
        System.out.print("Enter Mail ID: ");
        String mailId = sc.nextLine();
        System.out.print("Enter Password: ");
        String pwd = sc.nextLine();

        if (service.signIn(mailId, pwd)) {
            System.out.println("Login Successful!");
            userMenu();
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    private void userMenu() {
        while (true) {
            view.showUserMenu();
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> compose();
                case 2 -> viewInbox();
                case 3 -> trash();
                case 4 -> { service.signOut(); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void compose() {
        System.out.print("To: ");
        String to = sc.nextLine();
        System.out.print("Subject: ");
        String sub = sc.nextLine();
        System.out.print("Body: ");
        String body = sc.nextLine();

        System.out.println(service.composeMail(to, sub, body));
    }

    private void viewInbox() {
        User user = service.getLoggedInUser();
        if (user != null) {
            user.getInbox().forEach(System.out::println);
        }
    }

    private void trash() {
        System.out.print("Enter subject to trash: ");
        String sub = sc.nextLine();
        if (service.trashMail(sub)) {
            System.out.println("Mail moved to Trash.");
        } else {
            System.out.println("Mail not found!");
        }
    }
}
