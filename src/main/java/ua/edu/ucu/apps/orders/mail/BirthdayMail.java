package ua.edu.ucu.apps.orders.mail;

/** Birthday greeting letter strategy. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client)
                + "\n\nWishing you a wonderful birthday filled with flowers and joy!";
        return new Mail(client.getEmail(), "Happy birthday!", body);
    }
}
