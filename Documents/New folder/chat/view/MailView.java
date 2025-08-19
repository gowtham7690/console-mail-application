package view;

public class MailView {

    public void showWelcomeMenu() {
        System.out.println("\n=== Welcome to Simple Mail App ===");
        System.out.println("1. Sign Up");
        System.out.println("2. Sign In");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    public void showUserMenu() {
        System.out.println("\n--- User Menu ---");
        System.out.println("1. Compose Mail");
        System.out.println("2. View Inbox");
        System.out.println("3. Trash Mail");
        System.out.println("4. Sign Out");
        System.out.print("Enter your choice: ");
    }
}
