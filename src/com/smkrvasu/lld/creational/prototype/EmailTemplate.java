package com.smkrvasu.lld.creational.prototype;

import java.util.ArrayList;
import java.util.List;

public class EmailTemplate implements Prototype<EmailTemplate> {

    // Immutable
    private String subject;
    private String body;
    // Mutable deep copy
    private final List<String> attachments;

    public EmailTemplate(String subject, String body, List<String> attachments) {
        this.subject = subject;
        this.body = body;
        this.attachments = attachments;
    }

    @Override
    public EmailTemplate copy() {
        return new EmailTemplate(this.subject, this.body, new ArrayList<>(this.attachments));
    }
}
