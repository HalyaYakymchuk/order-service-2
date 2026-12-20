package ua.edu.ucu.apps.orders.mail;

import java.util.Objects;

/** Strategy: how a letter of one kind is written for a given client. */
public interface MailTemplate {
    Mail create(Client client);

    /** "Hi Taras!" for clients under 18, otherwise "Dear Mr. Taras," / "Dear Ms. Olena,". */
    static String greeting(Client client) {
        Objects.requireNonNull(client, "client must not be null");
        if (client.getAge() < 18) {
            return "Hi " + client.getName() + "!";
        }
        String title = client.getSex() == Sex.MALE ? "Mr." : "Ms.";
        return "Dear " + title + " " + client.getName() + ",";
    }
}
