package com.rajput.journalApp.service;

import com.rajput.journalApp.Service.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTest {

    @Autowired
    private EmailService emailService;

    @Test
    void testSendEmail() {
        emailService.sendEmail("sooraj.rawat@live.com", "Testing java SMTP", "ha bhai kya haal chaaal, dhanda paani masst chal rha h ?");
    }
}
