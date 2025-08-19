package model;

import java.util.*;

public class User {
    private String mailId;
    private String password;
    private List<Mail> inbox = new ArrayList<>();
    private List<Mail> sent = new ArrayList<>();
    private List<Mail> trash = new ArrayList<>();
    private List<Mail> failedMails = new ArrayList<>();

    public User(String mailId, String password) {
        this.mailId = mailId;
        this.password = password;
    }

    public String getMailId() { return mailId; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public List<Mail> getInbox() { return inbox; }
    public List<Mail> getSent() { return sent; }
    public List<Mail> getTrash() { return trash; }
    public List<Mail> getFailedMails() { return failedMails; }

    public void receiveMail(Mail mail) {
        inbox.add(mail);
    }
}
