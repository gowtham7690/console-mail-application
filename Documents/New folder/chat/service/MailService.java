package service;

import model.*;

import java.util.*;

public class MailService {
    private Map<String, User> users = new HashMap<>();
    private User loggedInUser = null;

    // Sign-up
    public boolean signUp(String mailId, String password) {
        if (users.containsKey(mailId)) {
            return false; // Already exists
        }
        if (!validateMailId(mailId) || !validatePassword(password)) {
            return false; 
        }
        users.put(mailId, new User(mailId, password));
        return true;
    }

    // Sign-in
    public boolean signIn(String mailId, String password) {
        User user = users.get(mailId);
        if (user != null && user.getPassword().equals(password)) {
            loggedInUser = user;
            return true;
        }
        return false;
    }

    public void signOut() {
        loggedInUser = null;
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }

    // Compose
    public String composeMail(String to, String subject, String body) {
        if (loggedInUser == null) return "Login first!";
        if (!users.containsKey(to)) {
            Mail failed = new Mail(loggedInUser.getMailId(), to, subject, body, "failed");
            loggedInUser.getFailedMails().add(failed);
            return "Invalid recipient! Added to Failed Mails.";
        }
        Mail mail = new Mail(loggedInUser.getMailId(), to, subject, body, "sent");
        loggedInUser.getSent().add(mail);
        users.get(to).receiveMail(new Mail(loggedInUser.getMailId(), to, subject, body, "inbox"));
        return "Mail sent successfully!";
    }

    public boolean trashMail(String subject) {
        if (loggedInUser == null) return false;
        Iterator<Mail> it = loggedInUser.getInbox().iterator();
        while (it.hasNext()) {
            Mail mail = it.next();
            if (mail.getSubject().equals(subject)) {
                loggedInUser.getTrash().add(mail);
                it.remove();
                return true;
            }
        }
        return false;
    }

    // Validation
    private boolean validateMailId(String mailId) {
        return mailId.matches("[a-zA-Z0-9._]+@zsma\\.in");
    }

    private boolean validatePassword(String password) {
        return password.matches("(?=(.*[A-Z]){2,})(?=(.*[a-z]){2,})(?=(.*[0-9]){2,}).{6,}");
    }
}
