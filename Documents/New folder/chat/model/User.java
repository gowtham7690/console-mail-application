package model;

public class Mail {
    private String from;
    private String to;
    private String subject;
    private String body;
    private String status; // inbox, sent, trash, failed

    public Mail(String from, String to, String subject, String body, String status) {
        this.from = from;
        this.to = to;
        this.subject = subject;
        this.body = body;
        this.status = status;
    }

    public String getFrom() { return from; }
    public String getTo() { return to; }
    public String getSubject() { return subject; }
    public String getBody() { return body; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return "From: " + from + " | To: " + to + " | Subject: " + subject + " | Body: " + body;
    }
}
