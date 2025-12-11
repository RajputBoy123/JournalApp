package com.rajput.journalApp.service;
import com.rajput.journalApp.Repository.UserRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @ParameterizedTest
    @CsvSource({
            "Sujal",
            "Rashi",

    })
    public void testfindByUserName(String name) {
        assertNotNull(userRepository.findByUsername(name));
    }
}
