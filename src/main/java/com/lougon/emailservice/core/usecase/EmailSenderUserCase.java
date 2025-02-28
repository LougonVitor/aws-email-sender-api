package com.lougon.emailservice.core.usecase;

public interface EmailSenderUserCase {
    void sendEmail(String to, String subject, String body);
}