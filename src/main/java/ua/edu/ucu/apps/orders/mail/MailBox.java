package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Collects what has to be sent; sendAll() writes each letter with its strategy and sends it. */
public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final List<MailInfo> queue = new ArrayList<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        this.templates = Objects.requireNonNull(templates, "templates must not be null");
        this.sender = Objects.requireNonNull(sender, "sender must not be null");
    }

    public void addMailInfo(MailInfo info) {
        queue.add(Objects.requireNonNull(info, "info must not be null"));
    }

    public int size() {
        return queue.size();
    }

    /** Sends everything and empties the box. Returns how many letters were sent. */
    public int sendAll() {
        List<MailInfo> batch = List.copyOf(queue);
        queue.clear();
        for (MailInfo info : batch) {
            sender.send(templates.create(info));
        }
        return batch.size();
    }
}
