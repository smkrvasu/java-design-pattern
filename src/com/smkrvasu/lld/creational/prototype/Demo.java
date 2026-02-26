package com.smkrvasu.lld.creational.prototype;

import java.util.List;

public class Demo {
    public static void main(String[] args) {
        // copy or clone existing object
        // no way to access instance variables

        EmailTemplate master = new EmailTemplate("Welcome", "Thanks for joining us.", List.of("terms.pdf"));

        // copy for user. no shared references
        EmailTemplate user = (EmailTemplate) master.copy();
        System.out.println(master);
        System.out.println(user);
    }
}
